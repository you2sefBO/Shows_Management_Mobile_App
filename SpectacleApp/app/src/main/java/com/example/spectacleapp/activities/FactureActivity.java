package com.example.spectacleapp.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;

import com.example.spectacleapp.R;
import com.example.spectacleapp.api.ApiClient;
import com.example.spectacleapp.api.ApiService;
import com.example.spectacleapp.models.Facture;
import com.example.spectacleapp.models.ReservationRequest;
import com.example.spectacleapp.models.Spectacle;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FactureActivity extends AppCompatActivity {

    private Spectacle spectacle;
    private String numeroF;
    private int nbPlaces;
    private double montantTotal;
    private String nom, prenom, email, tel, typeCarte;
    private RadioGroup radioGroupPaiement;
    private File pdfFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_facture);

        Toolbar toolbar = findViewById(R.id.detail_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Facture");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        spectacle = (Spectacle) getIntent().getSerializableExtra("spectacle");
        nbPlaces = getIntent().getIntExtra("nombrePlaces", 0);
        numeroF = getIntent().getStringExtra("numeroF");

        nom = getIntent().getStringExtra("nom");
        prenom = getIntent().getStringExtra("prenom");
        email = getIntent().getStringExtra("email");
        tel = getIntent().getStringExtra("tel");
        typeCarte = getIntent().getStringExtra("modes_paiement");

        montantTotal = spectacle.getPrix() * nbPlaces;


        ((TextView) findViewById(R.id.valTitre)).setText(spectacle.getTitre());
        ((TextView) findViewById(R.id.valNombrePlaces)).setText(String.valueOf(nbPlaces));
        ((TextView) findViewById(R.id.valPrixUnitaire)).setText(String.format("%.2f DT", spectacle.getPrix()));
        ((TextView) findViewById(R.id.valMontantTotal)).setText(String.format("%.2f DT", montantTotal));

        radioGroupPaiement = findViewById(R.id.radioGroupPaiement);
        Button btnPayer = findViewById(R.id.btnPayer);
        Button btnPartager = findViewById(R.id.btnPartagerFacture);
        btnPartager.setEnabled(false);

        btnPayer.setOnClickListener(v -> processPaiement());
        btnPartager.setOnClickListener(v -> partagerFacture());
    }

    private void processPaiement() {
        int selectedId = radioGroupPaiement.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Veuillez sélectionner un mode de paiement", Toast.LENGTH_SHORT).show();
            return;
        }

        String modePaiement = ((RadioButton) findViewById(selectedId)).getText().toString();

        ReservationRequest req = new ReservationRequest(
                spectacle.getIdSpec(),
                nbPlaces,
                nom + " " + prenom,
                email
        );

        ApiService api = ApiClient.getApiService();
        api.reserverPlaces(req).enqueue(new Callback<>() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if (response.isSuccessful()) {
                    Facture facture = new Facture(
                            numeroF != null ? numeroF : UUID.randomUUID().toString().substring(0, 8),
                            nom + " " + prenom,
                            spectacle.getTitre(),
                            nbPlaces,
                            montantTotal,
                            modePaiement,
                            LocalDateTime.now()
                    );
                    generatePDFAsync(facture);
                } else {
                    Toast.makeText(FactureActivity.this, "Erreur réservation serveur", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Toast.makeText(FactureActivity.this, "Échec de connexion au serveur", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void generatePDFAsync(Facture facture) {
        new Thread(() -> {
            try {
                pdfFile = new File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS),
                        "facture_" + System.currentTimeMillis() + ".pdf");

                PdfWriter writer = new PdfWriter(pdfFile);
                PdfDocument pdf = new PdfDocument(writer);
                Document document = new Document(pdf);

                document.add(new Paragraph("FACTURE N° " + facture.getNumeroFacture()).setBold().setFontSize(18));
                document.add(new Paragraph("Nom client: " + facture.getNomClient()));
                document.add(new Paragraph("Spectacle: " + facture.getSpectacle()));
                document.add(new Paragraph("Nombre de places: " + facture.getNombrePlaces()));
                document.add(new Paragraph("Montant total: " + facture.getPrixTotal() + " DT"));
                document.add(new Paragraph("Mode de paiement: " + facture.getModePaiement()));
                document.add(new Paragraph("Date: " + facture.getDatePaiement().toString()));

                document.close();

                runOnUiThread(() -> {
                    Toast.makeText(this, "Paiement réussi. PDF généré.", Toast.LENGTH_LONG).show();
                    findViewById(R.id.btnPartagerFacture).setEnabled(true);
                });

            } catch (IOException e) {
                runOnUiThread(() ->
                        Toast.makeText(this, "Erreur PDF: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
            }
        }).start();
    }

    private void partagerFacture() {
        if (pdfFile != null && pdfFile.exists()) {
            Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", pdfFile);

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("application/pdf");
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            startActivity(Intent.createChooser(shareIntent, "Partager la facture"));
        } else {
            Toast.makeText(this, "Fichier non trouvé", Toast.LENGTH_SHORT).show();
        }
    }
}

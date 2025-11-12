package com.example.spectacleapp.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.spectacleapp.R;
import com.example.spectacleapp.models.Spectacle;

import java.util.Objects;

public class ReservationActivity extends AppCompatActivity {

    private Spectacle spectacle;

    Spinner spinnerCarte;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation);


        spectacle = (Spectacle) getIntent().getSerializableExtra("spectacle");

        Toolbar toolbar = findViewById(R.id.toolbar_reservation);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        if (spectacle != null) {
            getSupportActionBar().setTitle(spectacle.getTitre());
        } else {
            getSupportActionBar().setTitle("Réservation");
        }


        spinnerCarte = findViewById(R.id.spinnerCategorie);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.modes_paiement,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCarte.setAdapter(adapter);


        TextView spectacleTitle = findViewById(R.id.spectacle_title);
        EditText editNom = findViewById(R.id.edtNom);
        EditText editPrenom = findViewById(R.id.edtPrenom);
        EditText editEmail = findViewById(R.id.edtEmail);
        EditText editTel = findViewById(R.id.edtTel);
        EditText editNbrPlaces = findViewById(R.id.edit_nbr_places);
        Button btnConfirmer = findViewById(R.id.btnValiderReservation);

        spectacleTitle.setText("Réserver : " + spectacle.getTitre());

        btnConfirmer.setOnClickListener(v -> {
            String nom = editNom.getText().toString();
            String prenom = editPrenom.getText().toString();
            String email = editEmail.getText().toString();
            String tel = editTel.getText().toString();
            String placesStr = editNbrPlaces.getText().toString();

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || tel.isEmpty() || placesStr.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            int placesDemandées = Integer.parseInt(placesStr);
            int placesDisponibles = spectacle.getNbrSpectateur();

            if (placesDemandées <= placesDisponibles) {
                double montantTotal = spectacle.getPrix() * placesDemandées;

                String typeCarte = spinnerCarte.getSelectedItem().toString();

                new AlertDialog.Builder(this)
                        .setTitle("Facture de réservation")
                        .setMessage("Spectacle : " + spectacle.getTitre() +
                                "\nNombre de places : " + placesDemandées +
                                "\nPrix unitaire : " + spectacle.getPrix() + " DT" +
                                "\nMontant total : " + montantTotal + " DT" +
                                "\n\nMode de paiement : " + typeCarte)

                        .setPositiveButton("Confirmer le paiement", (dialog, which) -> {


                            Intent intent = new Intent(this, FactureActivity.class);
                            intent.putExtra("spectacle", spectacle);
                            intent.putExtra("nom", nom);
                            intent.putExtra("prenom", prenom);
                            intent.putExtra("email", email);
                            intent.putExtra("tel", tel);
                            intent.putExtra("nombre_places", placesDemandées);
                            intent.putExtra("type_carte", typeCarte);
                            startActivity(intent);
                        })
                        .setNegativeButton("Annuler", null)
                        .show();

            } else {
                Toast.makeText(this,
                        "Places insuffisantes ! Il ne reste que " + placesDisponibles + " places.",
                        Toast.LENGTH_LONG).show();
            }
        });

    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

}

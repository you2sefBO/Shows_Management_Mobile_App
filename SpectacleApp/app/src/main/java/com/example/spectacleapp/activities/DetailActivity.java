package com.example.spectacleapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.example.spectacleapp.R;
import com.example.spectacleapp.models.Spectacle;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.Objects;

public class DetailActivity extends AppCompatActivity implements OnMapReadyCallback {

    private Spectacle spectacle;
    private MapView mapView;
    private static final String MAP_VIEW_BUNDLE_KEY = "MapViewBundleKey";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        spectacle = (Spectacle) getIntent().getSerializableExtra("spectacle");
        Toolbar toolbar = findViewById(R.id.detail_toolbar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        if (spectacle != null) {
            getSupportActionBar().setTitle(spectacle.getTitre());
        } else {
            getSupportActionBar().setTitle("Détails");
        }

        TextView titleTextView = findViewById(R.id.titreSpectacle);
        TextView descriptionTextView = findViewById(R.id.descriptionSpectacle);
        TextView typeTextView = findViewById(R.id.typeSpectacle);
        TextView priceTextView = findViewById(R.id.prixSpectacle);
        TextView dateTextView = findViewById(R.id.dateSpectacle);
        TextView hDebutTextView = findViewById(R.id.heureDebutSpectacle);
        TextView dureeSpectacleTextView = findViewById(R.id.dureeSpectacle);
        TextView spectacleLieuTextView = findViewById(R.id.nomSalle);
        TextView salleAdresseTextView = findViewById(R.id.adresseSalle);
        ImageView imageView = findViewById(R.id.imageSpectacle);
        Button reserverBtn = findViewById(R.id.btnReserver); // <-- bouton ici !

        titleTextView.setText(spectacle.getTitre());
        descriptionTextView.setText(spectacle.getDescription());
        typeTextView.setText(spectacle.getType());
        priceTextView.setText(String.valueOf(spectacle.getPrix()));
        dateTextView.setText(spectacle.getDateS());
        hDebutTextView.setText(String.valueOf(spectacle.getH_debut()));
        dureeSpectacleTextView.setText(String.valueOf(spectacle.getDureeS()));
        spectacleLieuTextView.setText(spectacle.getLieu().getNomLieu());
        salleAdresseTextView.setText(spectacle.getLieu().getAdresse());


        Glide.with(this).load(spectacle.getImageUrl()).into(imageView);

        reserverBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, ReservationActivity.class);
            intent.putExtra("spectacle", spectacle);
            startActivity(intent);
        });

        mapView = findViewById(R.id.mapView);
        Bundle mapViewBundle = null;
        if (savedInstanceState != null) {
            mapViewBundle = savedInstanceState.getBundle(MAP_VIEW_BUNDLE_KEY);
        }
        mapView.onCreate(mapViewBundle);
        mapView.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        LatLng salleLocation = new LatLng(
                spectacle.getLieu().getLatitude(),
                spectacle.getLieu().getLongitude()
        );
        googleMap.addMarker(new MarkerOptions().position(salleLocation).title(spectacle.getLieu().getNomLieu()));
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(salleLocation, 15));

    }

    @Override public void onResume() { super.onResume(); mapView.onResume(); }
    @Override public void onStart() { super.onStart(); mapView.onStart(); }
    @Override public void onStop() { super.onStop(); mapView.onStop(); }
    @Override public void onPause() { mapView.onPause(); super.onPause(); }
    @Override public void onDestroy() { mapView.onDestroy(); super.onDestroy(); }
    @Override public void onLowMemory() { super.onLowMemory(); mapView.onLowMemory(); }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Bundle mapViewBundle = outState.getBundle(MAP_VIEW_BUNDLE_KEY);
        if (mapViewBundle == null) {
            mapViewBundle = new Bundle();
            outState.putBundle(MAP_VIEW_BUNDLE_KEY, mapViewBundle);
        }
        mapView.onSaveInstanceState(mapViewBundle);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

}

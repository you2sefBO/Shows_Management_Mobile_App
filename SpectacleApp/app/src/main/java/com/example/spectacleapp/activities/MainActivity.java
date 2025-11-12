package com.example.spectacleapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spectacleapp.R;
import com.example.spectacleapp.adapters.SpectacleAdapter;
import com.example.spectacleapp.adapters.SpectacleData;
import com.example.spectacleapp.models.Spectacle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements SpectacleAdapter.OnSpectacleClickListener {

    private SpectacleAdapter adapter;
    private List<Spectacle> allSpectacles;
    private List<Spectacle> filteredSpectacles;

    private EditText searchInput;
    private Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_main);
        setSupportActionBar(toolbar);

        // Widgets
        searchInput = findViewById(R.id.search_input);
        searchButton = findViewById(R.id.search_button);

        // RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerSpectacles);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Données
        allSpectacles = SpectacleData.getSampleSpectacles();
        filteredSpectacles = new ArrayList<>(allSpectacles);

        // Adapter
        adapter = new SpectacleAdapter(this, filteredSpectacles, spectacle -> {
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("spectacle", spectacle);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        // Recherche dynamique avec TextWatcher (optionnel mais recommandé)
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().trim().toLowerCase();
                filteredSpectacles.clear();

                if (query.isEmpty()) {
                    filteredSpectacles.addAll(allSpectacles);
                } else {
                    for (Spectacle sp : allSpectacles) {
                        if (sp.getTitre().toLowerCase().contains(query)
                                || sp.getLieu().getNomLieu().toLowerCase().contains(query)
                                || sp.getLieu().getAdresse().toLowerCase().contains(query)) {
                            filteredSpectacles.add(sp);
                        }
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });


        searchButton.setOnClickListener(v -> {
            String query = searchInput.getText().toString().trim().toLowerCase();
            filteredSpectacles.clear();

            if (query.isEmpty()) {
                filteredSpectacles.addAll(allSpectacles);
            } else {
                for (Spectacle s : allSpectacles) {
                    if (s.getTitre().toLowerCase().contains(query)
                        || s.getLieu().getNomLieu().toLowerCase().contains(query)
                        || s.getLieu().getAdresse().toLowerCase().contains(query)) {
                        filteredSpectacles.add(s);
                    }
                }
            }

            adapter.notifyDataSetChanged();
        });

    }

    @Override
    public void onSpectacleClick(Spectacle spectacle) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("spectacle", spectacle);
        startActivity(intent);
    }
}

/*package com.example.spectacleapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;



import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spectacleapp.R;
import com.example.spectacleapp.adapters.SpectacleAdapter;
import com.example.spectacleapp.adapters.SpectacleData;
import com.example.spectacleapp.api.Constants;
import com.example.spectacleapp.models.Spectacle;
import com.example.spectacleapp.api.ApiClient;
import com.example.spectacleapp.api.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity implements SpectacleAdapter.OnSpectacleClickListener {

    private SpectacleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RecyclerView recyclerView = findViewById(R.id.recyclerSpectacles);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Toolbar toolbar = findViewById(R.id.toolbar_main);
        setSupportActionBar(toolbar);

        adapter = new SpectacleAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        loadSpectacles();
        /*ApiService apiService = retrofit.create(ApiService.class);

        apiService.getUpcomingSpectacles().enqueue(new Callback<List<Spectacle>>() {
            @Override
            public void onResponse(@NonNull Call<List<Spectacle>> call, @NonNull Response<List<Spectacle>> response) {
                if (response.isSuccessful()) {
                    List<Spectacle> spectacles = response.body();
                    if (spectacles != null) {
                        adapter = new SpectacleAdapter(MainActivity.this, spectacles, MainActivity.this);
                        recyclerView.setAdapter(adapter);
                    } else {
                        Toast.makeText(MainActivity.this, "Aucun spectacle trouvé", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Erreur lors du chargement", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Spectacle>> call, @NonNull Throwable t) {
                Toast.makeText(MainActivity.this, "Erreur: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }


    private void loadSpectacles() {

        List<Spectacle> fallbackList = SpectacleData.getSampleSpectacles();
        adapter.setList(fallbackList);
        /*ApiService apiService = ApiClient.getApiService();
        apiService.getUpcomingSpectacles().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Spectacle>> call, @NonNull Response<List<Spectacle>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setList(response.body());
                } else {

                    Toast.makeText(MainActivity.this, "Erreur API, chargement de données locales...", Toast.LENGTH_SHORT).show();
                    List<Spectacle> localList = SpectacleData.getSampleSpectacles();
                    adapter.setList(localList);
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Spectacle>> call, @NonNull Throwable t) {
                Toast.makeText(MainActivity.this, "Échec API: " + t.getMessage() + ". Chargement local...", Toast.LENGTH_LONG).show();
                Log.e("API", "Erreur: ", t);
                List<Spectacle> fallbackList = SpectacleData.getSampleSpectacles();
                adapter.setList(fallbackList);
            }
        });
    }

    @Override
    public void onSpectacleClick(Spectacle spectacle) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("spectacle", spectacle);
        startActivity(intent);
    }
}*/

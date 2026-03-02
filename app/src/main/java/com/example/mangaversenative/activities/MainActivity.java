package com.example.mangaversenative.activities;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaversenative.R;
// 👇 AQUI ESTÃO OS IMPORTS QUE FALTAVAM 👇
import com.example.mangaversenative.adapters.MangaAdapter;
import com.example.mangaversenative.api.MangaApiService;
import com.example.mangaversenative.api.RetrofitClient;
import com.example.mangaversenative.models.MangaResponse;
import com.example.mangaversenative.models.Manga;
// 👆 SEM ELES, O CÓDIGO FICA VERMELHO 👆

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MangaAdapter adapter;
    private List<Manga> listaMangas = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configura a Lista (RecyclerView)
        recyclerView = findViewById(R.id.recyclerViewMangas);

        // Se der erro no "R.id.recyclerViewMangas", verifique seu activity_main.xml
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            adapter = new MangaAdapter(this, listaMangas);
            recyclerView.setAdapter(adapter);
        }

        // Chama a API
        buscarMangas();
    }

    private void buscarMangas() {
        // Título na barra superior para debug
        if (getSupportActionBar() != null) {
            getSupportActionBar().setSubtitle("Buscando mangás...");
        }

        MangaApiService service = RetrofitClient.getService();
        Call<MangaResponse> call = service.searchManga("Solo Leveling");

        call.enqueue(new Callback<MangaResponse>() {
            @Override
            public void onResponse(Call<MangaResponse> call, Response<MangaResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Limpa e adiciona
                    listaMangas.clear();
                    listaMangas.addAll(response.body().getResults());
                    adapter.notifyDataSetChanged();

                    if (getSupportActionBar() != null) {
                        getSupportActionBar().setSubtitle("Encontrados: " + listaMangas.size());
                    }
                } else {
                    Log.e("API_ERROR", "Erro: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<MangaResponse> call, Throwable t) {
                Log.e("API_ERROR", "Falha: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Erro de Conexão", Toast.LENGTH_LONG).show();
            }
        });
    }
}
package com.example.mangaversenative.api;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient; // <--- Importante
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static final String BASE_URL = "https://consumet-api-nwwp.onrender.com/";
    private static Retrofit retrofit = null;

    public static MangaApiService getService() {
        if (retrofit == null) {

            // 1. Criamos um cliente HTTP mais "paciente" (60 segundos)
            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(60, TimeUnit.SECONDS) // Tempo para conectar
                    .readTimeout(60, TimeUnit.SECONDS)    // Tempo para esperar a resposta
                    .writeTimeout(60, TimeUnit.SECONDS)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client) // <--- Adicionamos o cliente aqui
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(MangaApiService.class);
    }
}
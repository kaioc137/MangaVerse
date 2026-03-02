package com.example.mangaversenative.api;

import com.example.mangaversenative.models.MangaResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface MangaApiService {

    // Aqui definimos a rota de busca.
    // {query} é o que o usuário vai digitar (ex: "Naruto")
    @GET("manga/mangadex/{query}")
    Call<MangaResponse> searchManga(@Path("query") String query);
}
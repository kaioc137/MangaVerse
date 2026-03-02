package com.example.mangaversenative.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

// Essa classe representa a RESPOSTA da API (que tem uma lista de resultados)
public class MangaResponse {

    // O campo no JSON chama "results", mas queremos usar essa lista
    @SerializedName("results")
    private List<Manga> results;

    public List<Manga> getResults() {
        return results;
    }
}
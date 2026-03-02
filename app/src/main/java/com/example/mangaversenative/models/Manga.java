package com.example.mangaversenative.models;

import com.google.gson.annotations.SerializedName;

// Essa classe representa UM mangá individual
public class Manga {

    @SerializedName("id")
    private String id;

    @SerializedName("title")
    private String title;

    @SerializedName("image") // A API manda "image", mas vamos usar como capa
    private String image;

    @SerializedName("description") // As vezes vem objeto, as vezes string (trataremos depois)
    private Object description;

    // Getters (O Android precisa deles para ler os dados)
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getImage() { return image; }
}
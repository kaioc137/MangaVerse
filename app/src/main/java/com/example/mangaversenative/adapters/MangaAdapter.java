package com.example.mangaversenative.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide; // A biblioteca mágica de imagens
import com.example.mangaversenative.R;
import com.example.mangaversenative.models.Manga;

import java.util.List;

public class MangaAdapter extends RecyclerView.Adapter<MangaAdapter.MangaViewHolder> {

    private Context context;
    private List<Manga> mangas;

    // Construtor: Recebe a lista de dados
    public MangaAdapter(Context context, List<Manga> mangas) {
        this.context = context;
        this.mangas = mangas;
    }

    // Cria o visual do item (infla o XML)
    @NonNull
    @Override
    public MangaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_manga, parent, false);
        return new MangaViewHolder(view);
    }

    // Preenche os dados (Texto e Imagem)
    @Override
    public void onBindViewHolder(@NonNull MangaViewHolder holder, int position) {
        Manga manga = mangas.get(position);

        // Define o Título
        holder.txtTitulo.setText(manga.getTitle());

        // Define a Imagem usando GLIDE (Carrega, faz cache e trata erros)
        Glide.with(context)
                .load(manga.getImage())
                .placeholder(android.R.drawable.ic_menu_gallery) // Imagem enquanto carrega
                .error(android.R.drawable.stat_notify_error)     // Imagem se der erro
                .into(holder.imgCapa);
    }

    // Diz quantos itens tem na lista
    @Override
    public int getItemCount() {
        return mangas.size();
    }

    // Classe interna que segura os componentes da tela (ViewHolder)
    public static class MangaViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCapa;
        TextView txtTitulo;

        public MangaViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCapa = itemView.findViewById(R.id.imgCapa);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
        }
    }
}
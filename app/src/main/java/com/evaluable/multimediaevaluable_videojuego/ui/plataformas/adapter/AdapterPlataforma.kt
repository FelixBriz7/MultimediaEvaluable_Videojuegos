package com.evaluable.multimediaevaluable_videojuego.ui.plataformas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.evaluable.multimediaevaluable_videojuego.databinding.ItemPlataformaBinding
import com.evaluable.multimediaevaluable_videojuego.domain.models.Plataforma
import com.evaluable.multimediaevaluable_videojuego.ui.plataformas.view.ViewHPlataforma

//Adaptador de las plataformas, igual que el de videojuegos pero sin funciones de borrar ni editar

class AdapterPlataforma(var listaPlataformas: List<Plataforma>) : RecyclerView.Adapter<ViewHPlataforma>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHPlataforma {
        val binding = ItemPlataformaBinding.inflate(LayoutInflater.from(parent.context), parent, false);
        return ViewHPlataforma(binding);
    }

    override fun onBindViewHolder(holder: ViewHPlataforma, position: Int) {
        holder.renderizar(listaPlataformas[position]);
    }

    override fun getItemCount(): Int = listaPlataformas.size;
}
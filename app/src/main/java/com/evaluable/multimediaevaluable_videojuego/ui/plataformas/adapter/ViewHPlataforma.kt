package com.evaluable.multimediaevaluable_videojuego.ui.plataformas.adapter

import androidx.recyclerview.widget.RecyclerView
import com.evaluable.multimediaevaluable_videojuego.databinding.ItemPlataformaBinding
import com.evaluable.multimediaevaluable_videojuego.domain.models.Plataforma

//ViewHolder de la tarjeta de plataforma. No tiene botones, solo pinta los datos

class ViewHPlataforma(var binding: ItemPlataformaBinding) : RecyclerView.ViewHolder(binding.root) {

    fun renderizar(plataforma: Plataforma) {
        binding.textViewPlataformaNombre.text = plataforma.nombre;
        binding.textViewPlataformaFabricante.text = plataforma.fabricante;
    }
}
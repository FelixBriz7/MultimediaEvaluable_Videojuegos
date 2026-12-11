package com.evaluable.multimediaevaluable_videojuego.ui.plataformas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.evaluable.multimediaevaluable_videojuego.databinding.ItemVideojuegoBinding
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego
import com.evaluable.multimediaevaluable_videojuego.ui.plataformas.view.ViewHVideojuego

/*
El adaptador es el "puente" entre la lista de datos y el RecyclerView.
El RecyclerView no sabe nada de videojuegos, asi que le va preguntando al adaptador:
 1. ¿Cuantas tarjetas hay? (getItemCount)
 2. ¿Como creo una tarjeta? (onCreateViewHolder)
 3. ¿Que pongo en la tarjeta numero X? (onBindViewHolder)
 */

class AdapterVideojuego(
    var listaVideojuegos: MutableList<Videojuego>,
    var deleteOnClick: (Int) -> Unit,
    var updateOnClick: (Int) -> Unit
) : RecyclerView.Adapter<ViewHVideojuego>() {

    /*
    Aqui le decimos al programa como crear una tarjeta nueva: inflamos
    con su clase Binding y se la damos al ViewHolder junto con la funcion de borrar.
     */

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHVideojuego {

        val layoutInflater = LayoutInflater.from(parent.context);

        //Inflamos la tarjeta (false = no la pegues todavia, ya lo hace el RecyclerView)
        val binding = ItemVideojuegoBinding.inflate(layoutInflater, parent, false);

        return ViewHVideojuego(binding, deleteOnClick, updateOnClick);
    }

    //Metemos los datos del videojuego de esa posicion dentro de la tarjeta

    override fun onBindViewHolder(holder: ViewHVideojuego, position: Int) {
        holder.renderizar(listaVideojuegos[position]);
    }

    //Le decimos al RecyclerView cuantas tarjetas tiene que pintar

    override fun getItemCount(): Int = listaVideojuegos.size;
}
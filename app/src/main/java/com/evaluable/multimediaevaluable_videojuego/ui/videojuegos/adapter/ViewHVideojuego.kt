package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.adapter

import androidx.recyclerview.widget.RecyclerView
import com.evaluable.multimediaevaluable_videojuego.databinding.ItemVideojuegoBinding
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
El ViewHolder es como un "marco de foto": recibe una tarjeta ya creada (binding)
y lo unico que hace es meterle dentro los datos de un videojuego.

Cuando hacemos scroll, el RecyclerView no crea tarjetas nuevas sin parar, sino que
reutiliza los marcos que ya no se ven y solo les cambia la foto. Es decir, ahorra memoria.

deleteOnClick es una funcion que nos pasan desde fuera (igual que en el ejemplo del profesor).
El ViewHolder no sabe borrar, solo avisa: "han pulsado la papelera en esta posicion"
 */

class ViewHVideojuego(
    var binding: ItemVideojuegoBinding,
    var deleteOnClick: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    //Metodo que pinta los datos del videojuego en cada TextView de la tarjeta

    fun renderizar(videojuego: Videojuego) {

        //Ponemos el nombre tal cual
        binding.textViewItemNombre.text = videojuego.nombre;

        //En el resto le añadimos delante una etiqueta para que se entienda que es cada dato
        binding.textViewItemPlataforma.text = "Plataforma: ${videojuego.plataforma}";
        binding.textViewItemGenero.text = "Genero: ${videojuego.genero}";
        binding.textViewItemAnio.text = "Año: ${videojuego.anio}";

        //Preparamos los botones de la tarjeta
        setOnClickListener();
    }

    private fun setOnClickListener() {

        //Boton papelera

        binding.buttonItemBorrar.setOnClickListener {

            /*
            bindingAdapterPosition nos dice que posicion de la lista ocupa ahora esta tarjeta.
            Comprobamos que no sea NO_POSITION, porque si el RecyclerView esta a mitad de
            una actualizacion la posicion puede no ser valida, es decir, es como preguntarle
            el numero de asiento a alguien que se esta cambiando de sitio
             */

            val posicion = bindingAdapterPosition;

            if (posicion != RecyclerView.NO_POSITION) {

                //Avisamos hacia fuera de que quieren borrar el juego de esta posicion
                deleteOnClick(posicion);
            }
        }
    }
}
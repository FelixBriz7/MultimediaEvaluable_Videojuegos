package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.adapter

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.model.GlideUrl
import com.bumptech.glide.load.model.LazyHeaders
import com.evaluable.multimediaevaluable_videojuego.R
import com.evaluable.multimediaevaluable_videojuego.databinding.ItemVideojuegoBinding
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
El ViewHolder: recibe una tarjeta ya creada (binding)
y lo unico que hace es meterle dentro los datos de un videojuego.

Cuando hacemos scroll, el RecyclerView no crea tarjetas nuevas sin parar, sino que
reutiliza los marcos que ya no se ven y solo les cambia la foto. Es decir, ahorra memoria.

deleteOnClick es una funcion que nos pasan desde fuera.
El ViewHolder no sabe borrar, solo avisa: "han pulsado la papelera en esta posicion"
 */

class ViewHVideojuego(
    var binding: ItemVideojuegoBinding,
    var deleteOnClick: (Int) -> Unit,
    var updateOnClick: (Int) -> Unit,
    var detailOnClick: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    //Metodo que pinta los datos del videojuego en cada TextView de la tarjeta

    fun renderizar(videojuego: Videojuego) {

        //Ponemos el nombre tal cual
        binding.textViewItemNombre.text = videojuego.nombre;

        //En el resto le añadimos delante una etiqueta para que se entienda que es cada dato
        binding.textViewItemPlataforma.text = "Plataforma: ${videojuego.plataforma}";
        binding.textViewItemGenero.text = "Genero: ${videojuego.genero}";
        binding.textViewItemAnio.text = "Año: ${videojuego.anio}";

        /*
        Wikipedia no deja descargar imagenes a apps que no dicen quienes son,
        asi que junto al enlace le mandamos un nombre (User-Agent).
        Si el juego no tiene enlace, pasamos null y Glide pone directamente el mando
         */
        val enlace = if (videojuego.imagen.isEmpty()) null else GlideUrl(
            videojuego.imagen,
            LazyHeaders.Builder().addHeader("User-Agent", "MultimediaEvaluableVideojuego/1.0 (Android)").build()
        );

        //Cargamos la imagen con Glide. Mientras carga, o si falla, sale el mando.
        //timeout: le damos 15 segundos para descargarla (por defecto solo espera 2,5 y en wifis lentas no llega)
        Glide.with(itemView.context)
            .load(enlace)
            .timeout(15000)
            .placeholder(R.drawable.ic_videojuego)
            .error(R.drawable.ic_videojuego)
            .centerCrop()
            .into(binding.imageViewItemVideojuego);

        //Preparamos los botones de la tarjeta
        setOnClickListener();
    }

    private fun setOnClickListener() {

        //Boton papelera

        binding.buttonItemBorrar.setOnClickListener {

            /*
            bindingAdapterPosition nos dice que posicion de la lista ocupa ahora esta tarjeta.
            Comprobamos que no sea NO_POSITION, porque si el RecyclerView esta a mitad de
            una actualizacion la posicion puede no ser valida
             */

            val posicion = bindingAdapterPosition;

            if (posicion != RecyclerView.NO_POSITION) {

                //Avisamos hacia fuera de que quieren borrar el juego de esta posicion
                deleteOnClick(posicion);
            }
        }

        //Boton lapiz, igual que la papelera pero avisa de que quieren editar

        binding.buttonItemEditar.setOnClickListener {
            val posicion = bindingAdapterPosition;
            if (posicion != RecyclerView.NO_POSITION) {
                updateOnClick(posicion);
            }
        }

        //Pulsar en cualquier parte de la tarjeta: avisamos de que quieren ver el detalle

        binding.root.setOnClickListener {
            val posicion = bindingAdapterPosition;
            if (posicion != RecyclerView.NO_POSITION) {
                detailOnClick(posicion);
            }
        }
    }
}
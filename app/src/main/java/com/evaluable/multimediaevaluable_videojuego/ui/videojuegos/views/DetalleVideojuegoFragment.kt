package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.bumptech.glide.load.model.GlideUrl
import com.bumptech.glide.load.model.LazyHeaders
import com.evaluable.multimediaevaluable_videojuego.R
import com.evaluable.multimediaevaluable_videojuego.data.DaoVideojuegos
import com.evaluable.multimediaevaluable_videojuego.databinding.FragmentDetalleVideojuegoBinding

/*
Esta es la pantalla de detalle de un videojuego.
Llegamos aqui con Navigation cuando el usuario pulsa una tarjeta del listado.
El listado no nos pasa el videojuego entero, solo su posicion en la lista,
y con esa posicion le pedimos el juego al DAO.

Esa posicion es el argumento "posicion" que hemos definido en el nav_graph
 */

class DetalleVideojuegoFragment : Fragment() {

    //Binding del layout fragment_detalle_videojuego para acceder a sus vistas
    lateinit var binding: FragmentDetalleVideojuegoBinding;

    /*
    Aqui recogemos los argumentos que nos han mandado al navegar hasta esta pantalla.
    La clase DetalleVideojuegoFragmentArgs no la escribimos nosotros, la genera Safe Args
    a partir del nav_graph. Como en el nav_graph pusimos un argumento llamado "posicion"
    de tipo entero, Safe Args nos crea args.posicion ya como Int.
    "by navArgs()" hace que se rellene solo la primera vez que lo usamos
     */
    val args: DetalleVideojuegoFragmentArgs by navArgs();

    //Inflamos el layout del detalle y lo devolvemos para que se muestre en pantalla

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDetalleVideojuegoBinding.inflate(inflater, container, false);
        return binding.root;
    }

    //onViewCreated se llama cuando la vista ya existe, asi que aqui ya podemos rellenarla

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState);

        /*
        Le pedimos al DAO la lista de videojuegos y cogemos el de la posicion
        que nos han pasado. Es la misma lista que usa el listado, asi que si
        hemos editado el juego, aqui ya sale con los datos nuevos
         */
        val videojuego = DaoVideojuegos.myDao.getVideojuegos()[args.posicion];

        //Ponemos el nombre tal cual
        binding.textViewDetalleNombre.text = videojuego.nombre;

        //En el resto le añadimos delante una etiqueta, igual que en la tarjeta
        binding.textViewDetallePlataforma.text = "Plataforma: ${videojuego.plataforma}";
        binding.textViewDetalleGenero.text = "Genero: ${videojuego.genero}";
        binding.textViewDetalleAnio.text = "Año: ${videojuego.anio}";

        /*
        Igual que en la tarjeta: Wikipedia no deja descargar imagenes a apps que no dicen
        quienes son, asi que junto al enlace le mandamos un nombre (User-Agent).
        Si el juego no tiene enlace, pasamos null y Glide pone directamente el mando
         */
        val enlace = if (videojuego.imagen.isEmpty()) null else GlideUrl(
            videojuego.imagen,
            LazyHeaders.Builder().addHeader("User-Agent", "MultimediaEvaluableVideojuego/1.0 (Android)").build()
        );

        //Cargamos la portada con Glide, dandole 15 segundos para descargarla igual que en la tarjeta
        Glide.with(this)
            .load(enlace)
            .timeout(15000)
            .placeholder(R.drawable.ic_videojuego)
            .error(R.drawable.ic_videojuego)
            .into(binding.imageViewDetalleImagen);

        /*
        Boton Volver. findNavController() nos da el "controlador" de Navigation,
        que es el que sabe por que pantallas hemos pasado.
        navigateUp() nos devuelve a la pantalla anterior, es decir, al listado,
        igual que si pulsamos el boton atras del movil
         */
        binding.buttonDetalleVolver.setOnClickListener {
            findNavController().navigateUp();
        }
    }
}
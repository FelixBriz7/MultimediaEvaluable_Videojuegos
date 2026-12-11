package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.controller

import android.widget.Toast
import com.evaluable.multimediaevaluable_videojuego.data.DaoVideojuegos
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.adapter.AdapterVideojuego
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.VideojuegosFragment
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.dialog.DialogBorrarVideojuego
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.dialog.DialogVideojuego
import androidx.navigation.fragment.findNavController
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.VideojuegosFragmentDirections
/*
El Controller: le pide los datos al DAO, crea el adaptador
y decide que pasa cuando el usuario pulsa algo. Es decir, el fragmento solo pone la pantalla
y el Controller es el que piensa.

Recibe el fragmento porque necesita acceder a su binding (el RecyclerView) y a su contexto
 */

class Controller(val fragment: VideojuegosFragment) {

    //Lista de videojuegos que vamos a enseñar y que podemos modificar (por eso Mutable)
    lateinit var listaVideojuegos: MutableList<Videojuego>;

    //Guardamos el adaptador para poder avisarle cuando cambie la lista
    lateinit var adapterVideojuego: AdapterVideojuego;

    //init se ejecuta nada mas crear el Controller
    init {
        initData();
    }

    /*
    Aqui le pedimos al DAO todos los videojuegos. El DAO nos da una lista normal (List)
    que no se puede cambiar, asi que con toMutableList() hacemos una copia que si se puede
    modificar, para poder borrar
     */

    private fun initData() {
        listaVideojuegos = DaoVideojuegos.myDao.getVideojuegos();
    }


    /*
Creamos el adaptador y le pasamos la lista y las tres funciones:
una para cuando pulsen la papelera, otra para el lapiz
y otra para cuando pulsen la tarjeta (ver el detalle)
 */

    fun setAdapter() {
        adapterVideojuego = AdapterVideojuego(
            listaVideojuegos,
            { pos -> delVideojuego(pos) },
            { pos -> updateVideojuego(pos) },
            { pos -> verDetalle(pos) }
        );
        fragment.binding.recyclerViewVideojuegos.adapter = adapterVideojuego;
    }

    /*
    Han pulsado la papelera. Antes de borrar mostramos el dialogo de confirmacion.
    Para lanzar un DialogFragment desde un fragmento necesitamos su parentFragmentManager,
    que es el "encargado" de gestionar los fragmentos
     */

    private fun delVideojuego(posicion: Int) {
        val dialog = DialogBorrarVideojuego(posicion, listaVideojuegos[posicion].nombre) { pos ->
            okOnBorrarVideojuego(pos);
        };
        dialog.show(fragment.parentFragmentManager, "Borrar videojuego");
    }

    //El usuario ha dicho que si en el dialogo

    private fun okOnBorrarVideojuego(posicion: Int) {



        //Le pedimos al DAO que lo quite de la lista
        DaoVideojuegos.myDao.deleteVideojuego(posicion);

        //Avisamos al adaptador SOLO de la posicion borrada, asi no repinta toda la lista
        adapterVideojuego.notifyItemRemoved(posicion);

        //Los Toast necesitan el contexto del Activity, por eso usamos requireContext()
        Toast.makeText(fragment.requireContext(), "Videojuego borrado", Toast.LENGTH_SHORT).show();
    }



    /*
    Han pulsado el boton "+". Abrimos el dialogo de videojuego pasandole null,
    es decir, no hay ningun juego que editar, asi que el dialogo sale con los campos vacios.
    Cuando el usuario pulse Aceptar, el dialogo nos devuelve el juego nuevo ("nuevo")
    y se lo pasamos a okOnNuevoVideojuego para que lo guarde
     */

    fun addVideojuego() {
        val dialog = DialogVideojuego(null) { nuevo ->
            okOnNuevoVideojuego(nuevo);
        };

        //Mostramos el dialogo con el parentFragmentManager, igual que el de borrar
        dialog.show(fragment.parentFragmentManager, "Nuevo videojuego");
    }

    //El usuario ha rellenado el dialogo y ha pulsado Aceptar

    private fun okOnNuevoVideojuego(videojuego: Videojuego) {

        //Le pedimos al DAO que lo añada al final de la lista
        DaoVideojuegos.myDao.addVideojuego(videojuego);

        /*
        El nuevo juego esta en la ultima posicion, que es el tamaño de la lista menos 1
        (porque las posiciones empiezan en 0). Avisamos al adaptador de que hay una tarjeta
        nueva en esa posicion para que la pinte
         */
        adapterVideojuego.notifyItemInserted(listaVideojuegos.size - 1);

        //Bajamos el RecyclerView hasta el final para que el usuario vea el juego que ha añadido
        fragment.binding.recyclerViewVideojuegos.scrollToPosition(listaVideojuegos.size - 1);

        //Avisamos de que se ha guardado
        Toast.makeText(fragment.requireContext(), "Videojuego añadido", Toast.LENGTH_SHORT).show();
    }

    /*
    Han pulsado el lapiz. Usamos el mismo dialogo que para crear, pero esta vez le pasamos
    el videojuego de esa posicion, asi el dialogo sale con sus datos ya escritos.
    Cuando pulse Aceptar nos devuelve el juego cambiado editado
     */

    private fun updateVideojuego(posicion: Int) {
        val dialog = DialogVideojuego(listaVideojuegos[posicion]) { editado ->
            okOnEditarVideojuego(posicion, editado);
        };
        dialog.show(fragment.parentFragmentManager, "Editar videojuego");
    }

    //El usuario ha cambiado los datos y ha pulsado Aceptar

    private fun okOnEditarVideojuego(posicion: Int, videojuego: Videojuego) {

        //Le pedimos al DAO que cambie el juego de esa posicion por el editado
        DaoVideojuegos.myDao.updateVideojuego(posicion, videojuego);

        //Avisamos al adaptador de que SOLO ha cambiado esa tarjeta, asi solo repinta esa
        adapterVideojuego.notifyItemChanged(posicion);

        //Avisamos de que se ha guardado el cambio
        Toast.makeText(fragment.requireContext(), "Videojuego editado", Toast.LENGTH_SHORT).show();
    }


    /*
    Han pulsado una tarjeta. VideojuegosFragmentDirections lo genera Safe Args a partir
    de la accion del nav_graph, y le pasamos la posicion como argumento.
    findNavController() es el que se encarga de cambiar de pantalla
     */

    private fun verDetalle(posicion: Int) {
        val action = VideojuegosFragmentDirections.actionVideojuegosFragmentToDetalleVideojuegoFragment(posicion);
        fragment.findNavController().navigate(action);
    }

}




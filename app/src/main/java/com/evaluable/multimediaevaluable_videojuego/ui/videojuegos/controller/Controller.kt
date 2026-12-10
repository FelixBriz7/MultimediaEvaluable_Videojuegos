package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.controller

import android.widget.Toast
import com.evaluable.multimediaevaluable_videojuego.data.DaoVideojuegos
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.adapter.AdapterVideojuego
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.VideojuegosFragment
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.dialog.DialogBorrarVideojuego

/*
El Controller es el "jefe de obra" del listado: le pide los datos al DAO, crea el adaptador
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
        listaVideojuegos = DaoVideojuegos.myDao.getVideojuegos().toMutableList();
    }

    /*
    Creamos el adaptador y se lo enchufamos al RecyclerView del fragmento.
    Le pasamos la lista y la funcion que tiene que ejecutar cuando pulsen la papelera:
    "pos -> delVideojuego(pos)" es decir, cuando nos avisen con una posicion, llamamos a delVideojuego
     */

    fun setAdapter() {
        adapterVideojuego = AdapterVideojuego(listaVideojuegos) { pos ->
            delVideojuego(pos);
        };
        fragment.binding.recyclerViewVideojuegos.adapter = adapterVideojuego;
    }

    /*
    Han pulsado la papelera. Antes de borrar mostramos el dialogo de confirmacion.
    Para lanzar un DialogFragment desde un fragmento necesitamos su parentFragmentManager,
    que es el "encargado" de gestionar los fragmentos (igual que en el ejemplo del profesor)
     */

    private fun delVideojuego(posicion: Int) {
        val dialog = DialogBorrarVideojuego(posicion, listaVideojuegos[posicion].nombre) { pos ->
            okOnBorrarVideojuego(pos);
        };
        dialog.show(fragment.parentFragmentManager, "Borrar videojuego");
    }

    //El usuario ha dicho que si en el dialogo

    private fun okOnBorrarVideojuego(posicion: Int) {

        //Quitamos el videojuego de la lista
        listaVideojuegos.removeAt(posicion);

        //Avisamos al adaptador SOLO de la posicion borrada, asi no repinta toda la lista
        adapterVideojuego.notifyItemRemoved(posicion);

        //Los Toast necesitan el contexto del Activity, por eso usamos requireContext()
        Toast.makeText(fragment.requireContext(), "Videojuego borrado", Toast.LENGTH_SHORT).show();
    }
}
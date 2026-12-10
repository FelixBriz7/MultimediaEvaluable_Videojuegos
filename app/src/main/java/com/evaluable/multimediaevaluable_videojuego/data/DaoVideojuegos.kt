package com.evaluable.multimediaevaluable_videojuego.data

import com.evaluable.multimediaevaluable_videojuego.domain.interfaces.InterfaceDao
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
Esta clase es el DAO, es decir, la que se encarga de ir a buscar los datos.
Es como el dependiente de una tienda: nosotros no entramos al almacen (Repository),
le pedimos al dependiente lo que queremos y el nos lo trae.
Ademas cumple el contrato de InterfaceDao, asi que esta obligado a tener sus metodos
 */

class DaoVideojuegos private constructor() : InterfaceDao {

    /*
    Aqui le decimos al programa que solo puede existir UN dependiente en toda la app.
    El constructor es privado, es decir, nadie desde fuera puede hacer
    DaoVideojuegos(), y la unica forma de usarlo es con DaoVideojuegos.myDao
     */

    companion object {

        //"by lazy" hace que el objeto no se cree hasta la primera vez que alguien lo usa,
        // y a partir de ahi siempre devuelve el mismo

        val myDao: DaoVideojuegos by lazy {

            //Aqui se crea el unico DAO de la app
            DaoVideojuegos();
        }
    }

    //Devuelve la lista de videojuegos que tiene guardada el Repository (la misma, no una copia)

    override fun getVideojuegos(): MutableList<Videojuego> = Repository.listaVideojuegos;

    //Añade el videojuego al final de la lista

    override fun addVideojuego(videojuego: Videojuego) {
        Repository.listaVideojuegos.add(videojuego);
    }

    //Cambia el videojuego de esa posicion por el editado

    override fun updateVideojuego(posicion: Int, videojuego: Videojuego) {
        Repository.listaVideojuegos[posicion] = videojuego;
    }

    //Borra el videojuego de esa posicion

    override fun deleteVideojuego(posicion: Int) {
        Repository.listaVideojuegos.removeAt(posicion);
    }
}
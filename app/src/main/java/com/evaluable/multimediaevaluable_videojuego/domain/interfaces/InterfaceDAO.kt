package com.evaluable.multimediaevaluable_videojuego.domain.interfaces

import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

interface InterfaceDao {

    //Metodo que devuelve la lista de todos los videojuegos
    fun getVideojuegos(): MutableList<Videojuego>;

    //Metodo que añade un videojuego nuevo
    fun addVideojuego(videojuego: Videojuego);

    //Metodo que cambia el videojuego de esa posicion por el editado
    fun updateVideojuego(posicion: Int, videojuego: Videojuego);

    //Metodo que borra el videojuego de esa posicion
    fun deleteVideojuego(posicion: Int);
}
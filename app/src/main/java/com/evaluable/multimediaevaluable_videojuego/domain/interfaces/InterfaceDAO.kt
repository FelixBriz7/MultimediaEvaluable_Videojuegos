package com.evaluable.multimediaevaluable_videojuego.domain.interfaces

import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

interface InterfaceDao {

    //Metodo que devuelve la lista de todos los videojuegos
    fun getVideojuegos(): List<Videojuego>;
}
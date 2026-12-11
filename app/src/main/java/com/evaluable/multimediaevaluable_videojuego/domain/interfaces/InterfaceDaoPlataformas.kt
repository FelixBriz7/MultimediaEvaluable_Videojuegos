package com.evaluable.multimediaevaluable_videojuego.domain.interfaces

import com.evaluable.multimediaevaluable_videojuego.domain.models.Plataforma

interface InterfaceDaoPlataformas {

    //Metodo que devuelve la lista de todas las plataformas
    fun getPlataformas(): List<Plataforma>;
}
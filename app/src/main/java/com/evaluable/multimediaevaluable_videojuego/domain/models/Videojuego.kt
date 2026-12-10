package com.evaluable.multimediaevaluable_videojuego.domain.models

/*
Esta es nuestra clase POJO, es decir, una clase que SOLO guarda datos y no hace nada mas.
 */

class Videojuego(
    var nombre: String,
    var plataforma: String,
    var genero: String,
    var anio: Int,
    var imagen: String //Enlace (URL) de la imagen del juego
) {

    override fun toString(): String {
        return "Videojuego(nombre='$nombre', plataforma='$plataforma', genero='$genero', anio=$anio, imagen='$imagen')";
    }
}
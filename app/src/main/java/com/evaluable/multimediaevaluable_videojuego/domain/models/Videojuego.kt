package com.evaluable.multimediaevaluable_videojuego.domain.models

/*
Esta es nuestra clase POJO, es decir, una clase que SOLO guarda datos y no hace nada mas.
Es como la ficha de un videojuego en una tienda: pone su nombre, en que consola se juega,
de que tipo es y en que año salio. Cada tarjeta (CardView) del listado va a pintar una de estas fichas
 */

class Videojuego(

    var nombre: String,
    var plataforma: String,
    var genero: String,
    var anio: Int
) {

    /*
    Aqui le decimos al programa como tiene que escribir el videojuego cuando lo sacamos por consola.
    Es decir, si hacemos println(videojuego) en vez de salir un codigo raro sale algo legible
    como Videojuego(nombre='Minecraft', plataforma='PC'...), y nos sirve para buscar errores
     */

    override fun toString(): String {
        return "Videojuego(nombre='$nombre', plataforma='$plataforma', genero='$genero', anio=$anio)";
    }
}
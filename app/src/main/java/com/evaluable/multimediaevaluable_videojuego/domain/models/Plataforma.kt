package com.evaluable.multimediaevaluable_videojuego.domain.models

//Clase POJO de las plataformas: solo guarda su nombre y quien la fabrica

class Plataforma(
    var nombre: String,
    var fabricante: String
) {

    override fun toString(): String {
        return "Plataforma(nombre='$nombre', fabricante='$fabricante')";
    }
}
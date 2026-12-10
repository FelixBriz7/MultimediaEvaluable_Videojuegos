package com.evaluable.multimediaevaluable_videojuego.domain.interfaces

import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
Esta interfaz es el "contrato" de acceso a datos.
Es como la carta de un restaurante: te dice QUE puedes pedir, pero no COMO se cocina.
Aqui le decimos al programa que cualquier DAO que firme este contrato esta obligado
a tener los metodos de abajo.

La ventaja es que si mañana cambiamos el Repository por una base de datos,
el resto de la app no se entera, porque sigue pidiendo lo mismo de la carta
 */

interface InterfaceDao {

    //Metodo que devuelve la lista de todos los videojuegos
    fun getVideojuegos(): List<Videojuego>;
}
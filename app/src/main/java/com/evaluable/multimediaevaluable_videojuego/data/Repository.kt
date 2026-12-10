package com.evaluable.multimediaevaluable_videojuego.data

import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
Repository es nuestro "almacen" de datos en memoria.
Al ser un object, solo existe UNO en toda la app, es decir, todos los que pidan
datos van al mismo almacen y ven los mismos videojuegos.

De momento los datos estan escritos a mano dentro del codigo; mas adelante
(en otras versiones) vendran de una base de datos o de internet
 */

object Repository {

    //Lista con los videojuegos que salen al abrir la app.
    //Cada linea es una ficha: nombre, plataforma, genero y año

    val listaVideojuegos: List<Videojuego> = listOf(
        Videojuego("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", "Aventura", 2023),
        Videojuego("God of War Ragnarök", "PS5", "Accion", 2022),
        Videojuego("Minecraft", "PC", "Sandbox", 2011),
        Videojuego("EA Sports FC 25", "PS5", "Deportes", 2024),
        Videojuego("Halo Infinite", "Xbox Series X", "Shooter", 2021),
        Videojuego("Mario Kart 8 Deluxe", "Nintendo Switch", "Carreras", 2017),
        Videojuego("Elden Ring", "PC", "Rol", 2022),
        Videojuego("Forza Horizon 5", "Xbox Series X", "Carreras", 2021)
    );
}
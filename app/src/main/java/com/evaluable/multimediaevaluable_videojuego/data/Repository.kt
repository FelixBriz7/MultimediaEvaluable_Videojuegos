package com.evaluable.multimediaevaluable_videojuego.data

import com.evaluable.multimediaevaluable_videojuego.domain.models.Plataforma
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
Repository es nuestro "almacen" de datos en memoria.
Al ser un object, solo existe UNO en toda la app, es decir, todos los que pidan
datos van al mismo almacen y ven los mismos videojuegos.

 */

object Repository {

    val listaVideojuegos: MutableList<Videojuego> = mutableListOf(
        Videojuego("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", "Aventura", 2023, "https://upload.wikimedia.org/wikipedia/en/f/fb/The_Legend_of_Zelda_Tears_of_the_Kingdom_cover.jpg"),
        Videojuego("God of War Ragnarök", "PS5", "Accion", 2022, "https://upload.wikimedia.org/wikipedia/en/e/ee/God_of_War_Ragnar%C3%B6k_cover.jpg"),
        Videojuego("Minecraft", "PC", "Sandbox", 2011, "https://upload.wikimedia.org/wikipedia/en/5/51/Minecraft_cover.png"),
        Videojuego("EA Sports FC 25", "PS5", "Deportes", 2024, "https://shared.akamai.steamstatic.com/store_item_assets/steam/apps/2669320/header.jpg"),
        Videojuego("Halo Infinite", "Xbox Series X", "Shooter", 2021, "https://upload.wikimedia.org/wikipedia/en/1/14/Halo_Infinite.png"),
        Videojuego("Mario Kart 8 Deluxe", "Nintendo Switch", "Carreras", 2017, "https://upload.wikimedia.org/wikipedia/en/b/b5/MarioKart8Boxart.jpg"),
        Videojuego("Elden Ring", "PC", "Rol", 2022, "https://upload.wikimedia.org/wikipedia/en/b/b9/Elden_Ring_Box_art.jpg"),
        Videojuego("Forza Horizon 5", "Xbox Series X", "Carreras", 2021, "https://upload.wikimedia.org/wikipedia/en/8/86/Forza_Horizon_5_cover_art.jpg")
    );



    //Lista de plataformas para el listado horizontal de arriba
    val listaPlataformas: MutableList<Plataforma> = mutableListOf(
        Plataforma("Nintendo Switch", "Nintendo"),
        Plataforma("PS5", "Sony"),
        Plataforma("Xbox Series X", "Microsoft"),
        Plataforma("PC", "Varios fabricantes"),
        Plataforma("Steam Deck", "Valve")
    );

}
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
        Videojuego("Red Dead Redemption 2", "PS5", "Aventura", 2018, "https://cdn.cloudflare.steamstatic.com/steam/apps/1174180/header.jpg"),
        Videojuego("God of War Ragnarök", "PS5", "Accion", 2022, "https://cdn.cloudflare.steamstatic.com/steam/apps/2322010/header.jpg"),
        Videojuego("Terraria", "PC", "Sandbox", 2011, "https://cdn.cloudflare.steamstatic.com/steam/apps/105600/header.jpg"),
        Videojuego("EA Sports FC 25", "PS5", "Deportes", 2024, "https://cdn.cloudflare.steamstatic.com/steam/apps/2669320/header.jpg"),
        Videojuego("Halo Infinite", "Xbox Series X", "Shooter", 2021, "https://cdn.cloudflare.steamstatic.com/steam/apps/1240440/header.jpg"),
        Videojuego("Need for Speed Heat", "Xbox Series X", "Carreras", 2019, "https://cdn.cloudflare.steamstatic.com/steam/apps/1222680/header.jpg"),
        Videojuego("Elden Ring", "PC", "Rol", 2022, "https://cdn.cloudflare.steamstatic.com/steam/apps/1245620/header.jpg"),
        Videojuego("Forza Horizon 5", "Xbox Series X", "Carreras", 2021, "https://cdn.cloudflare.steamstatic.com/steam/apps/1551360/header.jpg")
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
package com.example.mymatch.datos

import com.example.mymatch.modelo.Juego

object JuegoRepository {
    private val juegos = listOf(
        Juego(1, "Rocket League", "Deportes", "PC, PlayStation, Xbox, Switch", "Fútbol con coches. Se juega en equipos y gana quien mete más goles."),
        Juego(2, "Fortnite", "Battle royale", "PC, PlayStation, Xbox, Switch, móvil", "Cien jugadores caen en una isla y el último que queda en pie gana."),
        Juego(3, "Valorant", "Shooter táctico", "PC", "Dos equipos de cinco. Unos ponen una bomba y los otros la tienen que parar."),
        Juego(4, "GTA V", "Mundo abierto", "PC, PlayStation, Xbox", "Ciudad enorme para explorar, con misiones y golpes en grupo."),
        Juego(5, "Minecraft", "Construcción", "PC, PlayStation, Xbox, Switch, móvil", "Mundo de bloques donde se puede construir, explorar y sobrevivir."),
        Juego(6, "EA Sports FC 26", "Fútbol", "PC, PlayStation, Xbox, Switch", "Fútbol con equipos y ligas reales, solo o contra otros jugadores.")
    )

    fun getJuegos(): List<Juego> = juegos
}
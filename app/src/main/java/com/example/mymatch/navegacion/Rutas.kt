package com.example.mymatch.navegacion

object Rutas {
    const val AUTH = "auth"
    const val PRINCIPAL = "principal"

    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR_CLAVE = "recuperar_clave"

    const val INICIO = "inicio"
    const val JUEGOS = "juegos"
    const val MIS_PARTIDAS = "mis_partidas"
    const val ACERCA_DE = "acerca_de"
    const val DETALLE = "detalle/{partidaId}"

    fun detalle(partidaId: String) = "detalle/$partidaId"
}
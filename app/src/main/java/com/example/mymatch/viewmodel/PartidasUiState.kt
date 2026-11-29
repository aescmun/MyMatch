package com.example.mymatch.viewmodel

import com.example.mymatch.modelo.Partida

data class PartidasUiState(
    val partidas: List<Partida> = emptyList(),
    val idSeleccionado: String? = null,
    val partidaABorrar: Partida? = null,
    val mostrarDialogoAlta: Boolean = false,
    val partidaAEditar: Partida? = null
)
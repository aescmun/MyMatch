package com.example.mymatch.viewmodel

data class AuthUiState(
    val sesionIniciada: Boolean = false,
    val correo: String = "",
    val cargando: Boolean = false,
    val error: String? = null,
    val mensaje: String? = null
)
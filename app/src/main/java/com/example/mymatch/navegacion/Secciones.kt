package com.example.mymatch.navegacion

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.compose.material.icons.filled.Star

data class Seccion(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

val seccionesMenu = listOf(
    Seccion(Rutas.INICIO, "Inicio", Icons.Default.Home),
    Seccion(Rutas.JUEGOS, "Juegos", Icons.Default.Star),
    Seccion(Rutas.MIS_PARTIDAS, "Mis partidas", Icons.AutoMirrored.Filled.List),
    Seccion(Rutas.ACERCA_DE, "Acerca de", Icons.Default.Info)
)

fun NavDestination?.esSeccion(seccion: Seccion): Boolean =
    this?.route == seccion.ruta

fun NavDestination?.esNivelSuperior(): Boolean =
    seccionesMenu.any { this.esSeccion(it) }

fun NavController.irASeccion(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.INICIO) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
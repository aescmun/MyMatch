package com.example.mymatch

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mymatch.componentes.BarraInferior
import com.example.mymatch.componentes.BarraSuperior
import com.example.mymatch.componentes.ConfirmarBorradoDialog
import com.example.mymatch.componentes.ContenidoMenuLateral
import com.example.mymatch.componentes.PartidaDialog
import com.example.mymatch.navegacion.Rutas
import com.example.mymatch.navegacion.esNivelSuperior
import com.example.mymatch.navegacion.irASeccion
import com.example.mymatch.pantallas.PantallaAcercaDe
import com.example.mymatch.pantallas.PantallaDetalle
import com.example.mymatch.pantallas.PantallaInicio
import com.example.mymatch.pantallas.PantallaLogin
import com.example.mymatch.pantallas.PantallaPrincipal
import com.example.mymatch.pantallas.PantallaRecuperarClave
import com.example.mymatch.pantallas.PantallaRegistro
import com.example.mymatch.viewmodel.AuthViewModel
import com.example.mymatch.viewmodel.PartidasViewModel
import kotlinx.coroutines.launch
import com.example.mymatch.pantallas.PantallaJuegos

@Composable
fun AppPantallas(
    authViewModel: AuthViewModel = viewModel(),
    viewModel: PartidasViewModel = viewModel()
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val authState = authViewModel.uiState
    val uiState = viewModel.uiState

    val entrada by navController.currentBackStackEntryAsState()
    val destino = entrada?.destination

    val titulo = when (destino?.route) {
        Rutas.INICIO -> "Inicio"
        Rutas.JUEGOS -> "Juegos"
        Rutas.MIS_PARTIDAS -> "Mis partidas"
        Rutas.ACERCA_DE -> "Acerca de"
        Rutas.DETALLE -> "Detalle de partida"
        else -> "MyMatch"
    }
    val esNivelSuperior = destino.esNivelSuperior()
    val enAreaPrincipal = destino?.hierarchy?.any { it.route == Rutas.PRINCIPAL } == true

    val destinoInicial = remember {
        if (authState.sesionIniciada) Rutas.PRINCIPAL else Rutas.AUTH
    }

    fun entrar() {
        navController.navigate(Rutas.PRINCIPAL) {
            popUpTo(Rutas.AUTH) { inclusive = true }
        }
    }

    fun volverALogin() {
        authViewModel.onLimpiarMensajes()
        navController.popBackStack()
    }

    fun cerrarSesion() {
        scope.launch { drawerState.close() }
        authViewModel.onCerrarSesion()
        navController.navigate(Rutas.AUTH) {
            popUpTo(Rutas.PRINCIPAL) { inclusive = true }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = esNivelSuperior,
        drawerContent = {
            ContenidoMenuLateral(
                correo = authState.correo,
                destino = destino,
                onSeccionClick = { seccion ->
                    scope.launch { drawerState.close() }
                    navController.irASeccion(seccion.ruta)
                },
                onCerrarSesion = { cerrarSesion() }
            )
        }
    ) {
        Scaffold(
            topBar = {
                if (enAreaPrincipal) {
                    BarraSuperior(
                        titulo = titulo,
                        esNivelSuperior = esNivelSuperior,
                        onAbrirMenu = { scope.launch { drawerState.open() } },
                        onVolver = { navController.navigateUp() },
                        onInicio = { navController.popBackStack(route = Rutas.INICIO, inclusive = false) },
                        onNuevaPartida = { viewModel.onAnadirClick() },
                        onCerrarSesion = { cerrarSesion() }
                    )
                }
            },
            bottomBar = {
                if (esNivelSuperior) {
                    BarraInferior(
                        destino = destino,
                        onSeccionClick = { seccion -> navController.irASeccion(seccion.ruta) }
                    )
                }
            },
            floatingActionButton = {
                if (destino?.route == Rutas.MIS_PARTIDAS) {
                    FloatingActionButton(onClick = { viewModel.onAnadirClick() }) {
                        Icon(Icons.Default.Add, contentDescription = "Añadir partida")
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = destinoInicial,
                modifier = Modifier.padding(innerPadding)
            ) {
                navigation(route = Rutas.AUTH, startDestination = Rutas.LOGIN) {
                    composable(Rutas.LOGIN) {
                        PantallaLogin(
                            cargando = authState.cargando,
                            error = authState.error,
                            onEntrar = { email, clave ->
                                authViewModel.onEntrar(email, clave) { entrar() }
                            },
                            onIrARegistro = {
                                authViewModel.onLimpiarMensajes()
                                navController.navigate(Rutas.REGISTRO)
                            },
                            onIrARecuperar = {
                                authViewModel.onLimpiarMensajes()
                                navController.navigate(Rutas.RECUPERAR_CLAVE)
                            }
                        )
                    }
                    composable(Rutas.REGISTRO) {
                        BackHandler { volverALogin() }
                        PantallaRegistro(
                            cargando = authState.cargando,
                            error = authState.error,
                            onRegistrar = { email, clave ->
                                authViewModel.onRegistrar(email, clave) { entrar() }
                            },
                            onVolver = { volverALogin() }
                        )
                    }
                    composable(Rutas.RECUPERAR_CLAVE) {
                        BackHandler { volverALogin() }
                        PantallaRecuperarClave(
                            cargando = authState.cargando,
                            error = authState.error,
                            mensaje = authState.mensaje,
                            onEnviar = { email -> authViewModel.onEnviarRecuperacion(email) },
                            onVolver = { volverALogin() }
                        )
                    }
                }

                navigation(route = Rutas.PRINCIPAL, startDestination = Rutas.INICIO) {
                    composable(Rutas.INICIO) {
                        PantallaInicio(
                            totalPartidas = uiState.partidas.size,
                            victorias = uiState.partidas.count { it.resultado == "Victoria" },
                            onVerPartidas = { navController.irASeccion(Rutas.MIS_PARTIDAS) }
                        )
                    }
                    composable(Rutas.JUEGOS) {
                        PantallaJuegos(juegos = uiState.juegos)
                    }
                    composable(Rutas.MIS_PARTIDAS) {
                        PantallaPrincipal(
                            partidas = uiState.partidas,
                            onPartidaClick = { partida -> navController.navigate(Rutas.detalle(partida.id)) }
                        )
                    }
                    composable(Rutas.ACERCA_DE) {
                        PantallaAcercaDe()
                    }
                    composable(
                        route = Rutas.DETALLE,
                        arguments = listOf(navArgument("partidaId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val partidaId = backStackEntry.arguments?.getString("partidaId")
                        val partida = uiState.partidas.find { it.id == partidaId }
                        if (partida != null) {
                            PantallaDetalle(
                                partida = partida,
                                onEditar = { viewModel.onEditarClick(partida) },
                                onBorrar = { viewModel.onBorrarClick(partida) }
                            )
                        }
                    }
                }
            }

            BackHandler(enabled = drawerState.isOpen) {
                scope.launch { drawerState.close() }
            }
        }
    }

    uiState.partidaABorrar?.let { partida ->
        ConfirmarBorradoDialog(
            partida = partida,
            onCancelar = { viewModel.onCancelarBorrado() },
            onConfirmar = {
                viewModel.onConfirmarBorrado()
                navController.popBackStack()
            }
        )
    }

    if (uiState.mostrarDialogoAlta) {
        PartidaDialog(
            onCancelar = { viewModel.onCerrarDialogoAlta() },
            onGuardar = { juego, fecha, modo, resultado, marcador, duracion, comentario ->
                viewModel.onGuardarNueva(juego, fecha, modo, resultado, marcador, duracion, comentario)
            }
        )
    }

    uiState.partidaAEditar?.let { partida ->
        PartidaDialog(
            partidaAEditar = partida,
            onCancelar = { viewModel.onCerrarDialogoEdicion() },
            onGuardar = { juego, fecha, modo, resultado, marcador, duracion, comentario ->
                viewModel.onGuardarEdicion(partida.id, juego, fecha, modo, resultado, marcador, duracion, comentario)
            }
        )
    }
}
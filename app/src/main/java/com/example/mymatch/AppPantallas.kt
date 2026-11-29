package com.example.mymatch

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mymatch.componentes.ConfirmarBorradoDialog
import com.example.mymatch.componentes.PartidaDialog
import com.example.mymatch.pantallas.PantallaDetalle
import com.example.mymatch.pantallas.PantallaLogin
import com.example.mymatch.pantallas.PantallaPrincipal
import com.example.mymatch.pantallas.PantallaRecuperarClave
import com.example.mymatch.pantallas.PantallaRegistro
import com.example.mymatch.viewmodel.AuthViewModel
import com.example.mymatch.viewmodel.PantallaAcceso
import com.example.mymatch.viewmodel.PartidasViewModel

@Composable
fun AppPantallas(
    authViewModel: AuthViewModel = viewModel(),
    viewModel: PartidasViewModel = viewModel()
) {
    val authState = authViewModel.uiState

    if (!authState.sesionIniciada) {
        BackHandler(enabled = authState.pantalla != PantallaAcceso.LOGIN) {
            authViewModel.onVolverALogin()
        }

        when (authState.pantalla) {
            PantallaAcceso.LOGIN -> PantallaLogin(
                cargando = authState.cargando,
                error = authState.error,
                onEntrar = { email, clave -> authViewModel.onEntrar(email, clave) },
                onIrARegistro = { authViewModel.onIrARegistro() },
                onIrARecuperar = { authViewModel.onIrARecuperar() }
            )
            PantallaAcceso.REGISTRO -> PantallaRegistro(
                cargando = authState.cargando,
                error = authState.error,
                onRegistrar = { email, clave -> authViewModel.onRegistrar(email, clave) },
                onVolver = { authViewModel.onVolverALogin() }
            )
            PantallaAcceso.RECUPERAR -> PantallaRecuperarClave(
                cargando = authState.cargando,
                error = authState.error,
                mensaje = authState.mensaje,
                onEnviar = { email -> authViewModel.onEnviarRecuperacion(email) },
                onVolver = { authViewModel.onVolverALogin() }
            )
        }
        return
    }

    val uiState = viewModel.uiState

    val partidaSeleccionada = uiState.partidas.find { it.id == uiState.idSeleccionado }

    BackHandler(enabled = partidaSeleccionada != null) {
        viewModel.onVolver()
    }

    if (partidaSeleccionada == null) {
        PantallaPrincipal(
            partidas = uiState.partidas,
            onPartidaClick = { partida -> viewModel.onPartidaClick(partida) },
            onAnadirClick = { viewModel.onAnadirClick() },
            onCerrarSesion = { authViewModel.onCerrarSesion() }
        )
    } else {
        PantallaDetalle(
            partida = partidaSeleccionada,
            onVolver = { viewModel.onVolver() },
            onEditar = { viewModel.onEditarClick(partidaSeleccionada) },
            onBorrar = { viewModel.onBorrarClick(partidaSeleccionada) }
        )
    }

    uiState.partidaABorrar?.let { partida ->
        ConfirmarBorradoDialog(
            partida = partida,
            onCancelar = { viewModel.onCancelarBorrado() },
            onConfirmar = { viewModel.onConfirmarBorrado() }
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
package com.example.mymatch.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mymatch.modelo.Juego
import com.example.mymatch.modelo.portadaDe

@Composable
fun PantallaJuegos(juegos: List<Juego>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Juegos disponibles para todos los usuarios. Solo se pueden consultar.",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        items(juegos, key = { it.id }) { juego ->
            JuegoCard(juego = juego)
        }
    }
}

@Composable
fun JuegoCard(juego: Juego) {
    OutlinedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(portadaDe(juego.nombre)),
                contentDescription = "Portada de ${juego.nombre}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = juego.nombre,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${juego.genero} · ${juego.plataformas}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = juego.descripcion,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
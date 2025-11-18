package com.example.raw

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VistaPrincipal()
        }
    }
}

@Composable
fun VistaPrincipal() {
    // Contexto de Android, necesario para crear el MediaPlayer
    val context = LocalContext.current

    // mediaPlayer es una variable que Compose recuerda (remember)
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()          // ocupa toda la pantalla
            .padding(24.dp),        // margen por los lados
        verticalArrangement = Arrangement.Center,          // centrado vertical
        horizontalAlignment = Alignment.CenterHorizontally // centrado horizontal
    ) {

        Button(onClick = {
            // Si ya había uno creado, lo liberamos
            mediaPlayer?.release()

            // Creamos un MediaPlayer con el mp3 de res/raw
            mediaPlayer = MediaPlayer.create(context, R.raw.introcut)
            mediaPlayer?.start()
        }) {
            Text(text = "Reproducir sonido")
        }
    }
}

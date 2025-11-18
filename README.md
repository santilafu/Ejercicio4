#📱 Actividad 4 – Aplicación Multimedia (Kotlin + Jetpack Compose)

Este proyecto es una app sencilla en Android hecha para la actividad del Tema 3 de Programación Multimedia y Dispositivos Móviles.
La idea es mostrar a los nuevos compañeros cómo funciona la reproducción de audio dentro de Android usando Kotlin y Jetpack Compose.

## 🎯 Objetivo de la app

- Integrar contenido multimedia (un archivo de audio MP3).

- Usar las clases básicas para gestionar y reproducir sonido.

- Diseñar una interfaz simple con un botón que reproduce audio.

- Mostrar cómo se gestiona el ciclo de vida del MediaPlayer.

## ⚙️ Tecnologías usadas

- Kotlin

- Jetpack Compose

- Android SDK 36

- MediaPlayer para reproducir sonido

- Carpeta res/raw para almacenar contenido multimedia

## 📂 Estructura del proyecto
````
app/
├── src/
│   ├── main/
│   │   ├── java/com.example.ejercicio3/
│   │   │     └── MainActivity.kt
│   │   ├── res/
│   │   │   ├── raw/
│   │   │   │    └── IntroCut.mp3
│   │   │   ├── drawable/
│   │   │   ├── values/
│   │   │   └── xml/
└── build.gradle.kts
````

## 🎵 Gestión multimedia usada

En esta app se ha usado la clase:

- MediaPlayer

  - Sirve para:

    - Crear un reproductor de audio.

    - Cargar un archivo desde /res/raw.

    - Reproducir, pausar, parar y liberar memoria.
  - El recurso se carga así:

    - MediaPlayer.create(context, R.raw.introcut)

## 🧩 Código principal del botón
```kotlin
Button(
onClick = {
mediaPlayer?.release()
mediaPlayer = MediaPlayer.create(context, R.raw.introcut)
mediaPlayer.start()
}
) {
Text("Reproducir sonido")
}
```

Este botón hace lo justo:

- Si ya estaba sonando algo, se libera.

- Se crea un nuevo reproductor.

- Reproduce el audio.

## 🎨 Diseño de la interfaz (Resumen)

La pantalla se compone de:

- Una columna centrada

- Un botón grande

- Un texto indicando la función

- El diseño se hizo completo con Jetpack Compose, sin XML.

## 📄 Boceto de la interfaz

Pantalla única:
````
   [        Reproducir sonido        ]

````

Todo centrado, limpio y fácil de usar.

## 🧪 Cómo probarlo

- Abrir el proyecto en Android Studio.

- Asegurarse de que el MP3 está dentro de res/raw.

- Ejecutar en un emulador o dispositivo físico.

- Tocar “Reproducir sonido”.
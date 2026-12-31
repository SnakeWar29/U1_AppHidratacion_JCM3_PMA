package com.example.u1_apphidratacion_jcm3_pma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/// PRUEBA DEL PRIMER PUSH O CAMBIO

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Establece el contenido de la actividad utilizando Jetpack Compose.
        setContent {
            // Aplica el tema visual de Material Design 3 a toda la aplicación.
            MaterialTheme {
                AppNavegacion()
            }
        }
    }
}

@Composable
fun AppNavegacion() {
    // Controla la pantalla actual de la aplicación ("principal" o "segunda")
    var pantallaActual by remember { mutableStateOf("principal") }

    if (pantallaActual == "principal") {
        PantallaHidratacion(onIrASegundaVista = { pantallaActual = "segunda" })
    } else {
        SegundaVista(onVolver = { pantallaActual = "principal" })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
// Define una función que construye una interfaz de usuario reutilizable en Jetpack Compose.
@Composable
fun PantallaHidratacion(onIrASegundaVista: () -> Unit = {}) {
    // Crea un estado reactivo. Cuando este valor cambia, Jetpack Compose redibuja automáticamente las partes de la interfaz que lo utilizan.
    var vasosTomados by remember { mutableIntStateOf(0) }
    val metaDiaria = 8

    // Calcula el porcentaje de avance de 0 a 1.0 (formato solicitado para LinearProgressBar)
    val progreso = (vasosTomados.toFloat() / metaDiaria).coerceIn(0f, 1f)
    val metaCumplida = vasosTomados >= metaDiaria // devuelve true cuando los vatos tomados alcanzan 8
    val mensajeEstado = if (metaCumplida) { // si metaCumplida es true
        "Meta cumplida" // guarda en la variable el mensaje de exito
    } else { // si no es true
        "Faltan ${metaDiaria - vasosTomados} vasos" // muestra mensaje de cuantos vasos faltan
    }

    // Proporciona la estructura visual principal de Material Design 3
    Scaffold(
        topBar = { // barra superior
            // Muestra una barra superior con el título centrado siguiendo los estándares de Material 3.
            CenterAlignedTopAppBar(
                title = { Text("LLEVA EL CONTROL DE TU HIDRATACION DIARIA") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            // Crea un botón flotante principal
            FloatingActionButton(
                onClick = { vasosTomados++ } // al dar click, se le suma +1 al contador
            ) {
                // Muestra un ícono vectorial estándar de Material Design.
                Icon(
                    imageVector = Icons.Default.Add, // se usa iconos pre definidos por MaterialDesign, en este caso el signo +
                    contentDescription = "Icono para sumar +1 al contador de vasos"
                )
            }
        }
    ) { rellenoInterno -> // M3 sabe el espacio de las barras superior e inferior y las almacena en esta variable
        // Organiza los elementos de la app de forma vertical, uno debajo del otro.
        Column(
            modifier = Modifier // SE UTILIZA MODIFIER PARA DAR ESTILOS (COMPOSE)
                .fillMaxSize()
                .padding(rellenoInterno) // padding dependiendo de la variable rellenoInterno para ajustar automaticamente el tamaño y no salirse del rango
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Crea un contenedor con esquinas redondeadas y colores dinamicos
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (metaCumplida) { // si la meta cumplida es true
                        MaterialTheme.colorScheme.tertiaryContainer // tono verde de exito
                    } else { // si la meta cumplida es flase
                        MaterialTheme.colorScheme.surfaceVariant // color neutral
                    }
                )
            ) {
                Column(
                    modifier = Modifier // MODIFIER CON COMPOSE
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Muestra en pantalla un texto con estilo definido por MaterialDesign3
                    Text(
                        text = "Vasos tomados hoy",
                        style = MaterialTheme.typography.titleMedium // headlineSmall, titleLarge definidos por M3
                    )

                    // espacio vacio separando los elementos
                    Spacer(modifier = Modifier.height(8.dp))

                    Text( // texto dando estilo pre definido por M3
                        text = "$vasosTomados / $metaDiaria", // vasos tomados / meta diaria
                        style = MaterialTheme.typography.displayMedium // headlineSmall, titleLarge definidos por M3
                    )

                    Spacer(modifier = Modifier.height(16.dp)) // espacio vacio

                    // Muestra una barra de progreso horizontal indicando visualmente el avance hacia la meta.

                    LinearProgressIndicator( // Se usa barra de progreso pre definido por M3
                        progress = { progreso },// progress equivale a nuestra variable progreso || Valor lambda obligatorio ||
                        modifier = Modifier // MODIFIER para darle estilos
                            .fillMaxWidth()
                            .height(10.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp)) // espacio vacio

                    Text(
                        text = mensajeEstado, // Se muestra el mensaje personalizado definido anteriormente
                        style = MaterialTheme.typography.bodyLarge // texto pre definido por m3
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp)) // espacio vacio

            // Organiza los elementos de forma horizontal
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp) // se define el espacio horiztonal de cada elemento
            ) {
                // Crea un botón secundario que solo tiene un contorno (sin relleno sólido).
                //
                OutlinedButton( // Boton con contorno y fond otransparente ortorgado por M3
                    onClick = { if (vasosTomados > 0) vasosTomados-- }, // si los vasos tomados son mayores a 0, le resta 1
                    enabled = vasosTomados > 0 // solo se habilita si los vasos tomados son superiores a 0
                ) {
                    Text("Quitar un vaso") // texto
                }

                Button( // Boton con fondo y texto otorgado por m3 (Reiniciar)
                    onClick = { vasosTomados = 0 },// cuando se le de click, el contador vuelve a 0
                    enabled = vasosTomados > 0 // solo se habilita si los vasos tomados son superioes a 0
                ) {
                    Icon( // Funcion de M3 para un icono de "recarga"
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Reiniciar contador"
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text("Reiniciar") // texto al lado derecho
                }
            }

            Spacer(modifier = Modifier.height(24.dp)) // espacio vacio

            // Botón en la parte inferior para dirigir a la segunda vista
            Button(
                onClick = onIrASegundaVista
            ) {
                Text("Ir a 2da Vista")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SegundaVista(onVolver: () -> Unit) {
    // Lista de consejos de hidratación y salud
    val consejos = listOf(
        "Bebe un vaso de agua al despertar" to "Ayuda a activar tu organismo y rehidratarte tras horas de sueño.",
        "Lleva siempre una botella de agua" to "Tener agua cerca te recordará beberla de forma regular a lo largo del día.",
        "No esperes a tener sed" to "La sed es una señal de que tu cuerpo ya ha comenzado a deshidratarse.",
        "Consume frutas y verduras ricas en agua" to "Alimentos como la sandía, pepino y naranja ayudan a mantener la hidratación.",
        "Aumenta la ingesta al ejercitarte" to "Recupera los líquidos perdidos a través del sudor durante y después del ejercicio."
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Consejos de Salud") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { rellenoInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(rellenoInterno)
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "2da Vista",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Consejos para mantenerte hidratado y con buena salud:",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjetas dinámicas con cada consejo
            consejos.forEach { (titulo, descripcion) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = titulo,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = descripcion,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver a la vista principal")
            }
        }
    }
}

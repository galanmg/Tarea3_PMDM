package com.example.gamerlog.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.gamerlog.ui.viewmodel.GameViewModel

val GENEROS = listOf(
    "RPG", "Shooter", "Plataformas", "Metroidvania",
    "Arcade", "Aventura", "Estrategia", "Deportes", "Carreras", "Terror"
)
val ESTADOS = listOf("Pendiente", "Jugando", "Completado", "Abandonado")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGameScreen(
    onNavigateBack: () -> Unit,
        // Volver atrás al guardar o cancelar
    viewModel: GameViewModel = hiltViewModel()
) {
    var titulo by remember { mutableStateOf("") }
    var plataforma by remember { mutableStateOf("") }

    // Estado del desplegable de género (requerido)
    var generoSeleccionado by remember { mutableStateOf("RPG") }
    var generoExpanded by remember { mutableStateOf(false) }

    var estadoSeleccionado by remember { mutableStateOf("Pendiente") }
    var estadoExpanded by remember { mutableStateOf(false) }

    var tituloError by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo Videojuego") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Añade tu videojuego",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // --- Campo: Título ---
            OutlinedTextField(
                value = titulo,
                onValueChange = {
                    titulo = it
                    tituloError = false
                },
                label = { Text("Título *") },
                placeholder = { Text("Ej: Elden Ring") },
                isError = tituloError,
                supportingText = {
                    if (tituloError) Text("El título es obligatorio")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // --- Campo: Plataforma ---
            OutlinedTextField(
                value = plataforma,
                onValueChange = { plataforma = it },
                label = { Text("Plataforma") },
                placeholder = { Text("Ej: PC, PS5, Xbox, Switch") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // -------------------------------------------------------
            // REQUISITO OBLIGATORIO: Desplegable de Categoría/Género
            ExposedDropdownMenuBox(
                expanded = generoExpanded,
                onExpandedChange = { generoExpanded = !generoExpanded }
            ) {
                OutlinedTextField(
                    value = generoSeleccionado,
                    onValueChange = {},
                    readOnly = true,            // No se puede escribir, solo elegir
                    label = { Text("Categoría / Género *") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = generoExpanded)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = generoExpanded,
                    onDismissRequest = { generoExpanded = false }
                ) {
                    GENEROS.forEach { genero ->
                        DropdownMenuItem(
                            text = { Text(genero) },
                            onClick = {
                                generoSeleccionado = genero
                                generoExpanded = false
                            }
                        )
                    }
                }
            }

            // --- Desplegable de Estado ---
            ExposedDropdownMenuBox(
                expanded = estadoExpanded,
                onExpandedChange = { estadoExpanded = !estadoExpanded }
            ) {
                OutlinedTextField(
                    value = estadoSeleccionado,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Estado") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = estadoExpanded)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = estadoExpanded,
                    onDismissRequest = { estadoExpanded = false }
                ) {
                    ESTADOS.forEach { estado ->
                        DropdownMenuItem(
                            text = { Text(estado) },
                            onClick = {
                                estadoSeleccionado = estado
                                estadoExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Botón Guardar ---
            Button(
                onClick = {
                    // Validación: el título no puede estar vacío
                    if (titulo.isBlank()) {
                        tituloError = true
                        return@Button
                    }
                    // Guardar el juego a través del ViewModel
                    viewModel.saveGame(
                        titulo = titulo.trim(),
                        genero = generoSeleccionado,
                        plataforma = plataforma.trim().ifEmpty { "Sin especificar" },
                        estado = estadoSeleccionado
                    )
                    // Volver a la pantalla principal
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "GUARDAR",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

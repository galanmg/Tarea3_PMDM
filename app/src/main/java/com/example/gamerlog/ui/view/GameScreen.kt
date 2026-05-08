package com.example.gamerlog.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.gamerlog.ui.model.GameModel
import com.example.gamerlog.ui.viewmodel.GameViewModel


// REQUISITO: La imagen debe corresponder a la categoría
fun iconForGenre(genero: String): ImageVector {
    return when (genero.lowercase()) {
        "rpg"          -> Icons.Default.AutoAwesome
        "shooter"      -> Icons.Default.GpsFixed
        "plataformas"  -> Icons.Default.SportsEsports
        "metroidvania" -> Icons.Default.Explore
        "arcade"       -> Icons.Default.Casino
        "aventura"     -> Icons.Default.Hiking
        "estrategia"   -> Icons.Default.Psychology
        "deportes"     -> Icons.Default.SportsSoccer
        "carreras"     -> Icons.Default.DirectionsCar
        "terror"       -> Icons.Default.DarkMode
        else           -> Icons.Default.Gamepad
    }
}

// -------------------------------------------------------
// Pantalla Principal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    onGameClick: (Int) -> Unit,
    onAddGameClick: () -> Unit,
    viewModel: GameViewModel = hiltViewModel()
) {

    // Cada vez que cambia, compose redibuja la pantalla automáticamente
    val games by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🎮 GamerLog", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            // Botón "+" para añadir un juego nuevo
            FloatingActionButton(onClick = onAddGameClick) {
                Icon(Icons.Default.Add, contentDescription = "Añadir juego")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // --- Barra de Búsqueda ---
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                placeholder = { Text("Buscar juego o género...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.onSearchQueryChanged("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Limpiar")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // --- REQUISITO OBLIGATORIO: LazyVerticalGrid

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(bottom = 80.dp),  // espacio para el FAB
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(games) { game ->
                    GameGridItem(
                        game = game,
                        onClick = { onGameClick(game.id) }  // Pasa el ID al callback
                    )
                }
            }
        }
    }
}

// ----------------------------------------
// Componente: cada tarjeta del grid
@Composable
fun GameGridItem(
    game: GameModel,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.85f)
            .clickable { onClick() },
                // REQUISITO: al pulsar navega al detalle
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // REQUISITO: Icono que corresponde al género
            Icon(
                imageVector = iconForGenre(game.genero),
                contentDescription = game.genero,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = game.titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = game.genero,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

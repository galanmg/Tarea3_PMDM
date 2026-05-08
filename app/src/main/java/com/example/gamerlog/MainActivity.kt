package com.example.gamerlog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gamerlog.ui.theme.GamerLogTheme
import com.example.gamerlog.ui.view.AddGameScreen
import com.example.gamerlog.ui.view.DetailGameScreen
import com.example.gamerlog.ui.view.GameScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GamerLogTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GamerLogNavigation()
                }
            }
        }
    }
}

@Composable
fun GamerLogNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "game_list"  // Pantalla inicial
    ) {

        // Pantalla 1: Lista principal (Grid)
        composable("game_list") {
            GameScreen(
                onGameClick = { gameId ->
                    // Navegar al detalle pasando el ID como parámetro en la ruta
                    navController.navigate("game_detail/$gameId")
                },
                onAddGameClick = {
                    navController.navigate("add_game")
                }
            )
        }

        // Pantalla 2: Detalle del juego
        // {gameId} es un parámetro de la ruta (como un parámetro de URL)
        composable(
            route = "game_detail/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.IntType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getInt("gameId") ?: 0
            DetailGameScreen(
                gameId = gameId,
                onNavigateBack = { navController.popBackStack() }  // Volver atrás
            )
        }

        // Pantalla 3: Formulario para añadir juego
        composable("add_game") {
            AddGameScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
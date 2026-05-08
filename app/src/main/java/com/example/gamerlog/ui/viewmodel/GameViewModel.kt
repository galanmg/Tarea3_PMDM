package com.example.gamerlog.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamerlog.data.GameRepository
import com.example.gamerlog.ui.model.GameModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val repository: GameRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // REQUISITO OBLIGATORIO: Búsqueda reactiva con flatMapLatest

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<List<GameModel>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                repository.getAllGames()
            } else {
                repository.searchGames(query)
                    // Con filtro: juegos que coincidan
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),  // Para si nadie escucha 5s
            initialValue = emptyList()          // Empieza con lista vacía
        )

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    // Guarda un juego nuevo en la BD
    fun saveGame(titulo: String, genero: String, plataforma: String, estado: String) {
        // viewModelScope = corrutina que se cancela automáticamente al destruir el ViewModel
        viewModelScope.launch {
            repository.saveGame(
                GameModel(
                    id = 0,
                        // 0 = Room genera el ID automáticamente
                    titulo = titulo,
                    genero = genero,
                    plataforma = plataforma,
                    estado = estado
                )
            )
        }
    }

    fun getGameById(id: Int): Flow<GameModel?> = repository.getGameById(id)
        // Obtiene un juego por ID para la pantalla de detalle
}

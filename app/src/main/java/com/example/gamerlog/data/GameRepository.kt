package com.example.gamerlog.data

import com.example.gamerlog.data.local.GameDao
import com.example.gamerlog.data.local.GameEntity
import com.example.gamerlog.ui.model.GameModel
import com.example.gamerlog.ui.model.toEntity
import com.example.gamerlog.ui.model.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameRepository @Inject constructor(
    private val dao: GameDao
) {

    fun getAllGames(): Flow<List<GameModel>> =
        dao.getAllGames().map { list -> list.map { it.toModel() } }

    fun searchGames(query: String): Flow<List<GameModel>> =
        dao.searchGames(query).map { list -> list.map { it.toModel() } }

    fun getGameById(id: Int): Flow<GameModel?> =
        dao.getGameById(id).map { it?.toModel() }

    suspend fun saveGame(game: GameModel) {
        dao.insertGame(game.toEntity())
    }
}

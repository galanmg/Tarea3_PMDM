package com.example.gamerlog.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    @Query("SELECT * FROM videojuegos ORDER BY titulo ASC")
    fun getAllGames(): Flow<List<GameEntity>>

    @Query("SELECT * FROM videojuegos WHERE titulo LIKE '%' || :query || '%' OR genero LIKE '%' || :query || '%' ORDER BY titulo ASC")
    fun searchGames(query: String): Flow<List<GameEntity>>

    @Query("SELECT * FROM videojuegos WHERE id = :id")
    fun getGameById(id: Int): Flow<GameEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGame(game: GameEntity)
        // suspend para ejecutarlo en segundo plano

    // Borrar un juego (no pedido en la práctica, pero podría ser útil)
    @Delete
    suspend fun deleteGame(game: GameEntity)
}

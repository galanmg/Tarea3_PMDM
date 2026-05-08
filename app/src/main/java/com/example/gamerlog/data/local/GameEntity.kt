package com.example.gamerlog.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "videojuegos")
data class GameEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val titulo: String,
    val genero: String,
    val plataforma: String,
    val estado: String
        // En proceso, completado, pendiente, abandonado etc para trackear lo que tenemos en curso y lo que no
)

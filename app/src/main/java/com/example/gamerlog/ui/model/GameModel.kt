package com.example.gamerlog.ui.model

import com.example.gamerlog.data.local.GameEntity

data class GameModel(
    val id: Int,
    val titulo: String,
    val genero: String,
    val plataforma: String,
    val estado: String
)

// Funciones de conversión (mappers)
// De Entity (BD) → Model (UI)
fun GameEntity.toModel() = GameModel(
    id = this.id,
    titulo = this.titulo,
    genero = this.genero,
    plataforma = this.plataforma,
    estado = this.estado
)

// De Model (UI) → Entity (BD)
fun GameModel.toEntity() = GameEntity(
    id = this.id,
    titulo = this.titulo,
    genero = this.genero,
    plataforma = this.plataforma,
    estado = this.estado
)

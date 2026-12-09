package com.example.pokedex_v2.domain.model

data class Pokemon(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: List<String> = emptyList(),
    val moves: List<String> = emptyList(),
    val height: Double = 0.0,
    val weight: Double = 0.0,
    val isFavorite: Boolean = false,
    val nickname: String? = null,
    val trainerLevel: Int? = null,
    val battleNotes: String? = null
)

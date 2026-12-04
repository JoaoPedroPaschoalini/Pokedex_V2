package com.example.pokedex_v2.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemon_notes")
data class PokemonEntity(
    @PrimaryKey val pokemonId: Int,
    val name: String,
    val imageUrl: String,
    val isFavorite: Boolean = false,
    val nickname: String? = null,      // Valor opcional tratado com String?
    val trainerLevel: Int? = null,     // Valor opcional tratado com Int?
    val battleNotes: String? = null
)

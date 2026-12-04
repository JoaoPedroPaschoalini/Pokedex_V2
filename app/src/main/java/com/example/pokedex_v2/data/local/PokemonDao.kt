package com.example.pokedex_v2.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDao {

    @Query("SELECT * FROM pokemon_notes")
    fun getAllSavedPokemon(): Flow<List<PokemonEntity>>

    @Query("SELECT * FROM pokemon_notes WHERE pokemonId = :id")
    fun getPokemonById(id: Int): Flow<PokemonEntity?>

    @Query("SELECT * FROM pokemon_notes WHERE pokemonId = :id")
    suspend fun getPokemonByIdOnce(id: Int): PokemonEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePokemonNote(pokemon: PokemonEntity)

}
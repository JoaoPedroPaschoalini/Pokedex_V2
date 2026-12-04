package com.example.pokedex_v2.data.remote

import com.example.pokedex_v2.data.remote.dto.PokemonDetailDto
import retrofit2.http.Query
import com.example.pokedex_v2.data.remote.dto.PokemonListResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface PokeApiService {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 151,
        @Query("offset") offset: Int = 0
    ): PokemonListResponseDto

    @GET("pokemon/{id}")
    suspend fun getPokemonDetail(
        @Path("id") id: Int
    ): PokemonDetailDto



}
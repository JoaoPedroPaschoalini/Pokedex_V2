package com.example.pokedex_v2.data.remote

import com.example.pokedex_v2.BuildConfig
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object RetrofitClient {
    private val json = Json {
        ignoreUnknownKeys = true // Ignora campos da API que não mapeamos no DTO
        coerceInputValues = true
    }

    val apiService: PokeApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.POKEAPI_BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(PokeApiService::class.java)
    }
}
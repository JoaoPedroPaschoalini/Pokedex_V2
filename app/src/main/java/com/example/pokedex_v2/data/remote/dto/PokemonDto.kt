package com.example.pokedex_v2.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonListResponseDto(
    @SerialName("results") val results: List<PokemonItemDto>
)

@Serializable
data class PokemonItemDto(
    @SerialName("name") val name: String,
    @SerialName("url") val url: String
) {
    val id: Int
        get() = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull() ?: 0

    val imageUrl: String
        get() = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"
}

@Serializable
data class PokemonDetailDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("height") val height: Int,
    @SerialName("weight") val weight: Int,
    @SerialName("types") val types: List<PokemonTypeSlotDto>,
    @SerialName("moves") val moves: List<PokemonMoveSlotDto> = emptyList()
)

@Serializable
data class PokemonMoveSlotDto(
    @SerialName("move") val move: PokemonMoveDto
)

@Serializable
data class PokemonMoveDto(
    @SerialName("name") val name: String
)

@Serializable
data class PokemonTypeSlotDto(
    @SerialName("type") val type: PokemonTypeDto
)

@Serializable
data class PokemonTypeDto(
    @SerialName("name") val name: String
)
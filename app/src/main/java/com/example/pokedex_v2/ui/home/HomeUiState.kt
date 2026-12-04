package com.example.pokedex_v2.ui.home

import com.example.pokedex_v2.domain.model.Pokemon

interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Error(val message: String) : HomeUiState
    data class Success(
        val pokemonList: List<Pokemon>,
        val searchQuery: String = "",
        val showOnlyFavorites: Boolean = false
    ) : HomeUiState
}
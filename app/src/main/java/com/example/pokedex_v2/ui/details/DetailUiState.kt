package com.example.pokedex_v2.ui.details

import com.example.pokedex_v2.domain.model.Pokemon


    sealed interface DetailUiState {
        data object Loading : DetailUiState
        data class Error(val message: String) : DetailUiState
        data class Success(val pokemon: Pokemon) : DetailUiState
    }
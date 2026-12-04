package com.example.pokedex_v2.ui.form

data class NoteFormUiState(
    val pokemonId: Int = 0,
    val pokemonName: String = "",
    val imageUrl: String = "",
    val nickname: String = "",
    val trainerLevelInput: String = "",
    val battleNotes: String = "",
    val nicknameError: String? = null,
    val levelError: String? = null,
    val isSaving: Boolean = false,
    val isSavedSuccess: Boolean = false
)

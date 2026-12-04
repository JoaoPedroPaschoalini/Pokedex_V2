package com.example.pokedex_v2.ui.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.pokedex_v2.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NoteFormViewModel (
    private val pokemonId: Int,
    private val pokemonName: String,
    private val imageUrl: String,
    private val repository: PokemonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        NoteFormUiState(
            pokemonId = pokemonId,
            pokemonName = pokemonName,
            imageUrl = imageUrl
        )
    )
    val uiState: StateFlow<NoteFormUiState> = _uiState.asStateFlow()

    init {
        loadExistingNote()
    }

    private fun loadExistingNote() {
        viewModelScope.launch {
            val existing = repository.getPokemonDetail(pokemonId).firstOrNull()
            existing?.let { pokemon ->
                _uiState.update { state ->
                    state.copy(
                        nickname = pokemon.nickname.orEmpty(),
                        trainerLevelInput = pokemon.trainerLevel?.toString().orEmpty(),
                        battleNotes = pokemon.battleNotes.orEmpty()
                    )
                }
            }
        }
    }

    fun onNicknameChange(value: String) {
        _uiState.update {
            it.copy(nickname = value, nicknameError = null)
        }
    }

    fun onTrainerLevelChange(value: String) {
        _uiState.update {
            it.copy(trainerLevelInput = value, levelError = null)
        }
    }

    fun onBattleNotesChange(value: String) {
        _uiState.update { it.copy(battleNotes = value) }
    }

    fun saveNote() {
        val currentState = _uiState.value

        // Validação 1: Apelido obrigatório ou com tamanho mínimo
        val nicknameError = when {
            currentState.nickname.isBlank() -> "Informe um apelido para o seu Pokémon."
            currentState.nickname.length < 2 -> "O apelido deve ter pelo menos 2 caracteres."
            else -> null
        }

        // Validação 2: Nível opcional (Int?), mas se preenchido deve estar entre 1 e 100
        val parsedLevel: Int? = currentState.trainerLevelInput.trim().toIntOrNull()
        val levelError = when {
            currentState.trainerLevelInput.isNotBlank() && parsedLevel == null ->
                "Digite apenas números inteiros."
            parsedLevel != null && (parsedLevel < 1 || parsedLevel > 100) ->
                "O nível deve ser entre 1 e 100."
            else -> null
        }

        if (nicknameError != null || levelError != null) {
            _uiState.update {
                it.copy(nicknameError = nicknameError, levelError = levelError)
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            repository.saveTrainerNote(
                pokemonId = currentState.pokemonId,
                name = currentState.pokemonName,
                imageUrl = currentState.imageUrl,
                nickname = currentState.nickname.trim(),
                trainerLevel = parsedLevel,
                battleNotes = currentState.battleNotes.trim().takeIf { it.isNotEmpty() }
            )
            _uiState.update { it.copy(isSaving = false, isSavedSuccess = true) }
        }
    }

    companion object {
        fun provideFactory(
            pokemonId: Int,
            pokemonName: String,
            imageUrl: String,
            repository: PokemonRepository
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return NoteFormViewModel(pokemonId, pokemonName, imageUrl, repository) as T
                }
            }
    }
}
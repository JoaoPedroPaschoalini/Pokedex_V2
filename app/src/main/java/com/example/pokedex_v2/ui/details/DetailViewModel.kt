package com.example.pokedex_v2.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.pokedex_v2.data.repository.PokemonRepository
import com.example.pokedex_v2.domain.model.Pokemon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class DetailViewModel (
    private val pokemonId: Int,
    private val repository: PokemonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadDetail()
    }

    fun loadDetail() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            repository.getPokemonDetail(pokemonId)
                .catch {
                    _uiState.value = DetailUiState.Error(
                        "Erro ao buscar os detalhes do Pokémon #$pokemonId."
                    )
                }
                .collect { pokemon ->
                    _uiState.value = DetailUiState.Success(pokemon)
                }
        }
    }

    fun onToggleFavorite(pokemon: Pokemon) {
        viewModelScope.launch {
            repository.toggleFavorite(pokemon)
        }
    }

    companion object {
        fun provideFactory(
            pokemonId: Int,
            repository: PokemonRepository
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return DetailViewModel(pokemonId, repository) as T
                }
            }
    }
}
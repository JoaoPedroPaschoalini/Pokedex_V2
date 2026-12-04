package com.example.pokedex_v2.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.pokedex_v2.data.repository.PokemonRepository
import com.example.pokedex_v2.domain.model.Pokemon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: PokemonRepository
    ) : ViewModel() {

        private val _searchQuery = MutableStateFlow("")
        private val _showOnlyFavorites = MutableStateFlow(false)
        private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
        val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

        init {
            loadPokemon()
        }

        fun loadPokemon() {
            viewModelScope.launch {
                _uiState.value = HomeUiState.Loading

                combine(
                    repository.getPokemonList(),
                    _searchQuery,
                    _showOnlyFavorites
                ) { list, query, onlyFavorites ->
                    val filtered = list.filter { pokemon ->
                        val matchesQuery = query.isBlank() ||
                                pokemon.name.contains(query, ignoreCase = true) ||
                                pokemon.id.toString() == query.trim() ||
                                (pokemon.nickname?.contains(query, ignoreCase = true) == true)

                        val matchesFavorite = !onlyFavorites || pokemon.isFavorite
                        matchesQuery && matchesFavorite
                    }

                    if (filtered.isEmpty()) {
                        HomeUiState.Empty
                    } else {
                        HomeUiState.Success(
                            pokemonList = filtered,
                            searchQuery = query,
                            showOnlyFavorites = onlyFavorites
                        )
                    }
                }
                    .catch {
                        _uiState.value = HomeUiState.Error(
                            "Não foi possível carregar a Pokédex. Verifique sua conexão com a internet."
                        )
                    }
                    .collect { state ->
                        _uiState.value = state
                    }
            }
        }

        fun onSearchQueryChange(newQuery: String) {
            _searchQuery.value = newQuery
        }

        fun onToggleFavoritesFilter() {
            _showOnlyFavorites.value = !_showOnlyFavorites.value
        }

        fun onToggleFavorite(pokemon: Pokemon) {
            viewModelScope.launch {
                repository.toggleFavorite(pokemon)
            }
        }

        companion object {
            fun provideFactory(repository: PokemonRepository): ViewModelProvider.Factory =
                object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return HomeViewModel(repository) as T
                    }
                }
        }
    }
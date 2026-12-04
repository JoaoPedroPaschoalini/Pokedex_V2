package com.example.pokedex_v2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.pokedex_v2.data.repository.PokemonRepository
import com.example.pokedex_v2.ui.details.DetailScreen
import com.example.pokedex_v2.ui.details.DetailViewModel
import com.example.pokedex_v2.ui.form.NoteFormScreen
import com.example.pokedex_v2.ui.form.NoteFormViewModel
import com.example.pokedex_v2.ui.home.HomeScreen
import com.example.pokedex_v2.ui.home.HomeViewModel
import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute : NavKey

@Serializable
data class DetailRoute(val pokemonId: Int) : NavKey

@Serializable
data class NoteFormRoute(
    val pokemonId: Int,
    val pokemonName: String,
    val imageUrl: String
) : NavKey

@Composable
fun AppNavigation(repository: PokemonRepository) {
    // Gerencia a pilha de navegação de forma reativa e sobrevive a mudanças de configuração (rotação)
    val backStack = rememberNavBackStack(HomeRoute)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = { key ->
            when (key) {
                is HomeRoute -> NavEntry(key) {
                    val homeViewModel: HomeViewModel = viewModel(
                        factory = HomeViewModel.provideFactory(repository)
                    )
                    HomeScreen(
                        viewModel = homeViewModel,
                        onPokemonClick = { pokemonId ->
                            backStack.add(DetailRoute(pokemonId))
                        }
                    )
                }

                is DetailRoute -> NavEntry(key) {
                    val detailViewModel: DetailViewModel = viewModel(
                        key = "detail_${key.pokemonId}",
                        factory = DetailViewModel.provideFactory(
                            pokemonId = key.pokemonId,
                            repository = repository
                        )
                    )
                    DetailScreen(
                        viewModel = detailViewModel,
                        onBackClick = {
                            if (backStack.size > 1) {
                                backStack.removeLastOrNull()
                            }
                        },
                        onOpenTrainerNoteForm = { pokemon ->
                            backStack.add(
                                NoteFormRoute(
                                    pokemonId = pokemon.id,
                                    pokemonName = pokemon.name,
                                    imageUrl = pokemon.imageUrl
                                )
                            )
                        }
                    )
                }

                is NoteFormRoute -> NavEntry(key) {
                    val formViewModel: NoteFormViewModel = viewModel(
                        key = "form_${key.pokemonId}",
                        factory = NoteFormViewModel.provideFactory(
                            pokemonId = key.pokemonId,
                            pokemonName = key.pokemonName,
                            imageUrl = key.imageUrl,
                            repository = repository
                        )
                    )
                    NoteFormScreen(
                        viewModel = formViewModel,
                        onBackClick = {
                            if (backStack.size > 1) {
                                backStack.removeLastOrNull()
                            }
                        }
                    )
                }

                else -> NavEntry(key) {
                    // Fallback seguro caso uma chave desconhecida seja passada
                }
            }
        }
    )
}
package com.example.pokedex_v2.data.repository

import com.example.pokedex_v2.data.local.PokemonDao
import com.example.pokedex_v2.data.local.PokemonEntity
import com.example.pokedex_v2.data.remote.PokeApiService
import com.example.pokedex_v2.domain.model.Pokemon
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow

class PokemonRepository(
    private val apiService: PokeApiService,
    private val pokemonDao: PokemonDao
) {
    // Combina a lista remota da API com os favoritos/anotações salvos localmente no Room
    fun getPokemonList(): Flow<List<Pokemon>> {
        val remoteFlow = flow {
            val response = apiService.getPokemonList(limit = 151)
            emit(response.results)
        }

        return combine(remoteFlow, pokemonDao.getAllSavedPokemon()) { remoteList, localList ->
            val localMap = localList.associateBy { it.pokemonId }

            remoteList.map { dto ->
                val saved = localMap[dto.id]
                Pokemon(
                    id = dto.id,
                    name = dto.name.replaceFirstChar { it.uppercase() },
                    imageUrl = dto.imageUrl,
                    isFavorite = saved?.isFavorite ?: false,
                    nickname = saved?.nickname,
                    trainerLevel = saved?.trainerLevel,
                    battleNotes = saved?.battleNotes
                )
            }
        }
    }

    // Busca detalhes completos na API + dados salvos localmente no Room
    fun getPokemonDetail(id: Int): Flow<Pokemon> {
        val remoteDetailFlow = flow {
            val detail = apiService.getPokemonDetail(id)
            emit(detail)
        }

        return combine(remoteDetailFlow, pokemonDao.getPokemonById(id)) { detail, saved ->
            val imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${detail.id}.png"
            Pokemon(
                id = detail.id,
                name = detail.name.replaceFirstChar { it.uppercase() },
                imageUrl = imageUrl,
                types = detail.types.map { it.type.name.replaceFirstChar { c -> c.uppercase() } },
                moves = detail.moves
                    .take(10)
                    .map { slot ->
                        slot.move.name
                            .replace("-", " ")
                            .replaceFirstChar { c -> c.uppercase() }
                    },
                height = detail.height / 10.0, // API retorna em decímetros -> metros
                weight = detail.weight / 10.0, // API retorna em hectogramas -> kg
                isFavorite = saved?.isFavorite ?: false,
                nickname = saved?.nickname,
                trainerLevel = saved?.trainerLevel,
                battleNotes = saved?.battleNotes
            )
        }
    }

    // Alterna o estado de favorito no Room
    suspend fun toggleFavorite(pokemon: Pokemon) {
        val existing = pokemonDao.getPokemonByIdOnce(pokemon.id)
        val updated = existing?.copy(isFavorite = !existing.isFavorite)
            ?: PokemonEntity(
                pokemonId = pokemon.id,
                name = pokemon.name,
                imageUrl = pokemon.imageUrl,
                isFavorite = true
            )
        pokemonDao.savePokemonNote(updated)
    }

    // Salva os dados do formulário de anotações no Room
    suspend fun saveTrainerNote(
        pokemonId: Int,
        name: String,
        imageUrl: String,
        nickname: String?,
        trainerLevel: Int?,
        battleNotes: String?
    ) {
        val existing = pokemonDao.getPokemonByIdOnce(pokemonId)
        val updated = PokemonEntity(
            pokemonId = pokemonId,
            name = name,
            imageUrl = imageUrl,
            isFavorite = existing?.isFavorite ?: true,
            nickname = nickname?.takeIf { it.isNotBlank() },
            trainerLevel = trainerLevel,
            battleNotes = battleNotes?.takeIf { it.isNotBlank() }
        )
        pokemonDao.savePokemonNote(updated)
    }
}
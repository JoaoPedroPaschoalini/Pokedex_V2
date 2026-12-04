package com.example.pokedex_v2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pokedex_v2.data.local.AppDatabase
import com.example.pokedex_v2.data.remote.RetrofitClient
import com.example.pokedex_v2.data.repository.PokemonRepository
import com.example.pokedex_v2.ui.navigation.AppNavigation
import com.example.pokedex_v2.ui.theme.Pokedex_V2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pokedex_V2Theme {
                // Instancia o banco Room, Retrofit e Repository uma única vez
                val repository = remember {
                    val database = AppDatabase.getDatabase(applicationContext)
                    PokemonRepository(
                        apiService = RetrofitClient.apiService,
                        pokemonDao = database.pokemonDao()
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(repository = repository)
                }
            }
        }
    }
}
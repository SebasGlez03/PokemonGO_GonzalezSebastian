package gonzalez.sebastian.pokemongo_gonzalezsebastian.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import gonzalez.sebastian.pokemongo_gonzalezsebastian.data.models.Pokemon

class PokemonViewModel: ViewModel() {
    private val availablePokemon = listOf<Pokemon>(
        Pokemon("Pikachu", "Electric"),
        Pokemon("Bulbasaur", "Plant"),
        Pokemon("Charmander", "Fire"),
        Pokemon("Eevee", "Normal"),
        Pokemon("Mr. Mime", "Normal"),
        Pokemon("Vaporeon", "Water"),
        Pokemon("Leafeon", "Plant"),
        Pokemon("Raichu", "Electric"),
        Pokemon("Abra", "Psychic"),
        Pokemon("Gengar", "Ghost"),
        Pokemon("Dragonite", "Dragon"),
        Pokemon("Charizard", "Fire"),
        Pokemon("Squirtle", "Water"),
    )

    var wildPokemon by mutableStateOf<Pokemon?>(null)
        private set

    var capturedPokemon by mutableStateOf(listOf<Pokemon>())
        private  set

    var gonePokemon by mutableStateOf(false)
    private set

    fun searchPokemon(){
        wildPokemon = availablePokemon.random()
    }

    fun capturePokemon(){
        wildPokemon?.let {
            val isCaptured = (1..2).random()

            if (isCaptured == 1) {
                capturedPokemon = capturedPokemon + it
                gonePokemon = false
                wildPokemon = null
            } else {
                gonePokemon = true
                wildPokemon = null
            }
        }
    }
}
package gonzalez.sebastian.pokemongo_gonzalezsebastian.data.models

// Dice cuantos pokemones capturamos
data class CounterModel(val count: Int = 0)

// Los pokemones que capturamos
data class PokedexState(
    val team: List<Pokemon> = emptyList(),
    val lastCaptured: Pokemon? = null
)

// Clase de dominio
data class Pokemon(
    val name: String,
    val type: String
)
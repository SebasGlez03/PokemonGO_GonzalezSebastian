package gonzalez.sebastian.pokemongo_gonzalezsebastian.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import gonzalez.sebastian.pokemongo_gonzalezsebastian.viewmodel.PokemonViewModel

@Composable
fun PokemonScreen(innerPadding: PaddingValues, viewModel: PokemonViewModel = viewModel()) {
    Column(modifier = Modifier.fillMaxSize().padding(innerPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        Button(onClick = {viewModel.searchPokemon()}){
            Text("Buscar pokemon en la hierva")
        }
        Spacer(Modifier.height(18.dp))

        viewModel.wildPokemon?.let { pokemon ->
            Text("Apareció un: ${pokemon.name}")
            Spacer(Modifier.height(19.dp))

            Button(onClick = {viewModel.capturePokemon()}){
                Text("Capturar a ${pokemon.name}")
            }
        }

        if (viewModel.gonePokemon) {
            Text("El pokemon se escapó :(", color = Color.Red)
        } else {

        }

        Spacer(Modifier.height(18.dp))

        Text("Pokemones capturados ${viewModel.capturedPokemon.size}")

        LazyColumn{
            items(viewModel.capturedPokemon) { pokemon ->
                Text("${pokemon.name} - ${pokemon.type}")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonScreenPreview(){
    PokemonScreen(PaddingValues(5.dp))
}
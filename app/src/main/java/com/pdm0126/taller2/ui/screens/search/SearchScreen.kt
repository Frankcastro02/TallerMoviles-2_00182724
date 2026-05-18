package com.pdm0126.taller2.ui.screens.search

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.input.TextFieldValue

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onClick: (Int) -> Unit
) {

    val results by viewModel.results.collectAsState()
    var query by remember { mutableStateOf("") }

    Column {

        TextField(
            value = query,
            onValueChange = {
                query = it
                viewModel.search(it)
            },
            label = { Text("Buscar restaurante o plato") }
        )

        if (results.isEmpty() && query.isNotEmpty()) {
            Text("No se encontraron resultados")
        }

        LazyColumn {
            items(results) { restaurant ->
                Text(
                    text = restaurant.name,
                    modifier = Modifier.clickable {
                        onClick(restaurant.id)
                    }
                )
            }
        }
    }
}
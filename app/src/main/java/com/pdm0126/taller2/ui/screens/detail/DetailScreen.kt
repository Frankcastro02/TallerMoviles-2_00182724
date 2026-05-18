package com.pdm0126.taller2.ui.screens.detail

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage

@Composable
fun DetailScreen(id: Int, viewModel: DetailViewModel) {

    val context = LocalContext.current
    val restaurant = viewModel.getRestaurant(id)

    if (restaurant == null) {
        Text("Restaurante no encontrado")
        return
    }

    Column {
        Text(restaurant.name)
        Text(restaurant.description)

        LazyColumn {
            items(restaurant.menu) { dish ->

                Column {
                    AsyncImage(
                        model = dish.imageUrl,
                        contentDescription = dish.name
                    )

                    Text(dish.name)
                    Text(dish.description)

                    Button(onClick = {
                        Toast.makeText(
                            context,
                            "${dish.name} agregado al carrito",
                            Toast.LENGTH_SHORT
                        ).show()
                    }) {
                        Text("Agregar al carrito")
                    }
                }
            }
        }
    }
}
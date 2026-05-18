package com.pdm0126.taller2.ui.screens.home

import androidx.compose.runtime.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*

@Composable
fun HomeScreen(viewModel: HomeViewModel, onClick: (Int) -> Unit) {

    val restaurants by viewModel.restaurants.collectAsState()

    val categories = restaurants.flatMap { it.categories }.distinct()

    LazyColumn {
        categories.forEach { category ->

            item {
                Text(category)
            }

            val filtered = restaurants.filter { it.categories.contains(category) }

            item {
                LazyRow {
                    items(filtered) {
                        RestaurantCard(it) {
                            onClick(it.id)
                        }
                    }
                }
            }
        }
    }
}

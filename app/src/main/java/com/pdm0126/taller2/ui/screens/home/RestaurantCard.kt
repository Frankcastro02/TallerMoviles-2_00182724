package com.pdm0126.taller2.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil.compose.AsyncImage
import com.pdm0126.taller2.model.Restaurant

@Composable
fun RestaurantCard(restaurant: Restaurant, onClick: () -> Unit) {
    Column(modifier = Modifier.clickable { onClick() }) {
        AsyncImage(model = restaurant.imageUrl, contentDescription = restaurant.name)
        Text(restaurant.name)
    }
}

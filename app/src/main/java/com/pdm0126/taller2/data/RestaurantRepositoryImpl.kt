package com.pdm0126.taller2.data

import com.pdm0126.taller2.model.*

class RestaurantRepositoryImpl : RestaurantRepository {

    private val restaurants = listOf(
        Restaurant(
            id = 1,
            name = "Pizza Place",
            description = "Las mejores pizzas",
            imageUrl = "https://images.unsplash.com/photo-1611915365928-565c527a0590",
            categories = listOf("Italiana"),
            menu = listOf(
                Dish(
                    id = 1,
                    name = "Pizza Margarita",
                    description = "Clásica",
                    imageUrl = "https://images.unsplash.com/photo-1565299624946b28f40a0ae38"
                ),
                Dish(
                    id = 2,
                    name = "Pizza Pepperoni",
                    description = "Pepperoni",
                    imageUrl = "https://images.unsplash.com/photo-15343089834964fabb1a015ee"
                ),
                Dish(
                    id = 3,
                    name = "Pizza Hawaiana",
                    description = "Piña y jamón",
                    imageUrl = "https://images.unsplash.com/photo-1594007654729-407eedc4be65"
                )
            )
        )
    )

    override fun getRestaurants(): List<Restaurant> = restaurants

    override fun getRestaurantById(id: Int): Restaurant? {
        return restaurants.find { it.id == id }
    }
}
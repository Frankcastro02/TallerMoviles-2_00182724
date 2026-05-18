package com.pdm0126.taller2.ui.screens.detail

import androidx.lifecycle.ViewModel
import com.pdm0126.taller2.data.RestaurantRepositoryImpl

class DetailViewModel : ViewModel() {

    private val repo = RestaurantRepositoryImpl()

    fun getRestaurant(id: Int) = repo.getRestaurantById(id)
}
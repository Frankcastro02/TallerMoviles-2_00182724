package com.pdm0126.taller2.ui.screens.home

import androidx.lifecycle.ViewModel
import com.pdm0126.taller2.data.RestaurantRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {

    private val repo = RestaurantRepositoryImpl()

    private val _restaurants = MutableStateFlow(repo.getRestaurants())
    val restaurants = _restaurants.asStateFlow()
}

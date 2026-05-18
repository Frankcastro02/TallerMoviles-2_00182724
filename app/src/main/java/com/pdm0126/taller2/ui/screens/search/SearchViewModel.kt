package com.pdm0126.taller2.ui.screens.search

import androidx.lifecycle.ViewModel
import com.pdm0126.taller2.data.RestaurantRepositoryImpl
import com.pdm0126.taller2.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SearchViewModel : ViewModel() {

    private val repo = RestaurantRepositoryImpl()
    private val all = repo.getRestaurants()

    private val _results = MutableStateFlow<List<Restaurant>>(emptyList())
    val results = _results.asStateFlow()

    fun search(q: String) {
        _results.value = all.filter {
            it.name.contains(q, true) ||
                    it.menu.any { d -> d.name.contains(q, true) }
        }
    }
}
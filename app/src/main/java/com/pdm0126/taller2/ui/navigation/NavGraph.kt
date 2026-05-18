package com.pdm0126.taller2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

import com.pdm0126.taller2.ui.screens.home.HomeScreen
import com.pdm0126.taller2.ui.screens.home.HomeViewModel

import com.pdm0126.taller2.ui.screens.detail.DetailScreen
import com.pdm0126.taller2.ui.screens.detail.DetailViewModel

import com.pdm0126.taller2.ui.screens.search.SearchScreen
import com.pdm0126.taller2.ui.screens.search.SearchViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {

            val viewModel: HomeViewModel = viewModel()

            HomeScreen(
                viewModel = viewModel,
                onClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        composable("detail/{id}") { backStackEntry ->

            val id = backStackEntry.arguments
                ?.getString("id")
                ?.toIntOrNull() ?: 0

            val viewModel: DetailViewModel = viewModel()

            DetailScreen(
                id = id,
                viewModel = viewModel
            )
        }

        composable("search") {

            val viewModel: SearchViewModel = viewModel()

            SearchScreen(
                viewModel = viewModel,
                onClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }
    }
}

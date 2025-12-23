package com.example.billreminder.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.billreminder.BillViewModel
import com.example.billreminder.Screens.DetailsScreen
import com.example.billreminder.screens.AddEditBillScreen
import com.example.billreminder.screens.HistoryScreen
import com.example.billreminder.screens.HomeScreen

@Composable
fun NavGraph(viewModel: BillViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController = navController, viewModel = viewModel)
        }
        composable("details") {
            DetailsScreen(navController = navController, viewModel = viewModel)
        }
        composable("addEdit") {
            AddEditBillScreen(navController = navController, viewModel = viewModel)
        }
        composable("history") {
            HistoryScreen(navController = navController, viewModel = viewModel)
        }
    }
}

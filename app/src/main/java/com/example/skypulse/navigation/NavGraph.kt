package com.example.skypulse.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.skypulse.ui.theme.Screens.HomeScreen
import com.example.skypulse.ui.theme.Screens.NewsScreen.NewsFunction.NewsSection

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Weather.route
    ) {

        composable("weather") {
            HomeScreen()
        }

        composable("news") {
            NewsSection()
        }

        composable("settings") {
            Text("Settings Screen")
        }
    }
}
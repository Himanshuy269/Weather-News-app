package com.example.skypulse.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Weather : BottomNavItem(
        "weather",
        "Weather",
        Icons.Default.Cloud
    )

    data object News : BottomNavItem(
        "news",
        "News",
        Icons.Default.Newspaper
    )

    data object Settings : BottomNavItem(
        "settings",
        "Settings",
        Icons.Default.Settings
    )
}
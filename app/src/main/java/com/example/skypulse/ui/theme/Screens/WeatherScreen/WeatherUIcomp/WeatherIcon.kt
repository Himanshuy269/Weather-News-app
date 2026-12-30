package com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Color

@Composable
fun WeatherIcon(
    condition: String,
    modifier: Modifier = Modifier
) {

    val icon: ImageVector = when {

        condition.contains("clear", ignoreCase = true) ->
            Icons.Default.WbSunny

        condition.contains("cloud", ignoreCase = true) ->
            Icons.Default.Cloud

        condition.contains("rain", ignoreCase = true) ->
            Icons.Default.WaterDrop

        condition.contains("thunder", ignoreCase = true) ->
            Icons.Default.Thunderstorm

        condition.contains("snow", ignoreCase = true) ->
            Icons.Default.AcUnit

        else ->
            Icons.Default.Cloud
    }

    Icon(
        imageVector = icon,
        contentDescription = condition,
        modifier = modifier,
        tint = Color(0xFFFFB300)
    )
}

@Composable
fun HourlyWeatherIcon(
    weatherCode: Int,
    modifier: Modifier = Modifier
) {
    val icon: ImageVector = when (weatherCode) {

        0, 1 -> Icons.Default.WbSunny

        2, 3, 45, 48 -> Icons.Default.Cloud

        in 51..67, in 80..82 ->
            Icons.Default.WaterDrop

        in 71..77 ->
            Icons.Default.AcUnit

        in 95..99 ->
            Icons.Default.Thunderstorm

        else -> Icons.Default.Cloud
    }

    Icon(
        imageVector = icon,
        contentDescription = "Hourly weather",
        modifier = modifier,
        tint = Color(0xFFFFB300)
    )
}

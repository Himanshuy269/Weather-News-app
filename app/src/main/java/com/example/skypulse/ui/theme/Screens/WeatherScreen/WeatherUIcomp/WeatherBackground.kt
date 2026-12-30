package com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp

import androidx.compose.ui.graphics.Color

fun getWeatherBackground(condition: String): Color {

    return when {

        condition.contains("clear", ignoreCase = true) ->
            Color(0xFFF5B94C)

        condition.contains("cloud", ignoreCase = true) ->
            Color(0xFF64748B)

        condition.contains("rain", ignoreCase = true) ->
            Color(0xFF3977B8)

        condition.contains("thunder", ignoreCase = true) ->
            Color(0xFF394B68)

        condition.contains("snow", ignoreCase = true) ->
            Color(0xFF8DB9D8)

        else ->
            Color(0xFF607D8B)
    }
}

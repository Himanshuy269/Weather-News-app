package com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp

import androidx.compose.ui.graphics.Color

fun getWeatherTextColor(condition: String): Color {

    return when {

        condition.contains("clear", ignoreCase = true) ->
            Color(0xFF263238)

        condition.contains("cloud", ignoreCase = true) ->
            Color.White

        condition.contains("rain", ignoreCase = true) ->
            Color.White

        condition.contains("thunder", ignoreCase = true) ->
            Color.White

        condition.contains("snow", ignoreCase = true) ->
            Color(0xFF263238)

        else ->
            Color.White
    }
}

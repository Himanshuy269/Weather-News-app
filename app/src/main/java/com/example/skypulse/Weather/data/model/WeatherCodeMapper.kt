package com.example.skypulse.Weather.data.model

fun getWeatherConditionFromCode(weatherCode: Int): String {

    return when (weatherCode) {

        0 -> "Clear"

        1 -> "Mainly Clear"

        2 -> "Partly Cloudy"

        3 -> "Overcast"

        45, 48 -> "Fog"

        in 51..57 -> "Drizzle"

        in 61..67 -> "Rain"

        in 71..77 -> "Snow"

        in 80..82 -> "Rain Showers"

        in 85..86 -> "Snow Showers"

        in 95..99 -> "Thunderstorm"

        else -> "Unknown"
    }
}
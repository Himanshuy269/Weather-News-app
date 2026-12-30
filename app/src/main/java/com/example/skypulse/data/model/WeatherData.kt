package com.example.skypulse.data.model

data class WeatherData(
    val temperature: Double,
    val cityName: String,
    val humidity: Int,
    val windSpeed: Double,
    val condition: String,
    val feelsLike: Double
)
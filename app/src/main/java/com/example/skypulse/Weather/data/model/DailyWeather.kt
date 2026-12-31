package com.example.skypulse.Weather.data.model

data class DailyWeather(
    val date: String,
    val maxTemperature: Double,
    val minTemperature: Double,
    val weatherCode: Int,
    val precipitationProbability: Int
)
package com.example.skypulse.data.model

data class DailyWeather(
    val date: String,
    val maxTemperature: Double,
    val minTemperature: Double,
    val weatherCode: Int,
    val precipitationProbability: Int
)
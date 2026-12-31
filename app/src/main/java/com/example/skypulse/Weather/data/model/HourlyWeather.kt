package com.example.skypulse.Weather.data.model

data class HourlyWeather(
    val time: String,
    val temperature: Double,
    val precipitationProbability: Int,
    val weatherCode: Int
)

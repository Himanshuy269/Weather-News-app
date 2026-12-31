package com.example.skypulse.Weather.data.model

data class DailyResponse(
    val time: List<String>,
    val temperature_2m_max: List<Double>,
    val temperature_2m_min: List<Double>,
    val weather_code: List<Int>,
    val precipitation_probability_max: List<Int>
)
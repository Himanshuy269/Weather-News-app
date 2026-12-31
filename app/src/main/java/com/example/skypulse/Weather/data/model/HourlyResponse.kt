package com.example.skypulse.Weather.data.model

data class HourlyResponse(
    val time: List<String>,
    val temperature_2m: List<Double>,
    val precipitation_probability: List<Int>,
    val weather_code: List<Int>
)
package com.example.skypulse.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("current")
    val current: CurrentWeather,

    @SerializedName("hourly")
    val hourly: HourlyResponse,

    @SerializedName("daily")
    val daily: DailyResponse
    ) //represents the outer JSON object


data class CurrentWeather(
//Represents the nested current object
    @SerializedName("temperature_2m")
    val temperature: Double,

    @SerializedName("relative_humidity_2m")
    val humidity: Int,

    @SerializedName("apparent_temperature")
    val feelsLike: Double,

    @SerializedName("wind_speed_10m")
    val windSpeed: Double,

    @SerializedName("weather_code")
    val weatherCode: Int
)
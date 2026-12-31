package com.example.skypulse.Weather.data.repository

import com.example.skypulse.data.model.CityData
import com.example.skypulse.data.model.DailyWeather
import com.example.skypulse.data.model.HourlyWeather
import com.example.skypulse.data.model.WeatherResponse
import com.example.skypulse.data.network.GeocodingRetrofitInstance
import com.example.skypulse.data.network.RetrofitInstance

class WeatherRepository {
    private val api = RetrofitInstance.api
    private val cityApi = GeocodingRetrofitInstance.api

    suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ): WeatherResponse {

        return api.getCurrentWeather(
            latitude = latitude,
            longitude = longitude
        )
    }
    suspend fun searchCity(cityName: String): List<CityData> {
        val response = cityApi.searchCity(cityName)
        return response.results ?: emptyList()
    }
    fun getHourlyWeather(
        response: WeatherResponse
    ): List<HourlyWeather> {

        val hourly = response.hourly

        return hourly.time.indices.map { index ->

            HourlyWeather(
                time = hourly.time[index],
                temperature = hourly.temperature_2m[index],
                precipitationProbability =
                    hourly.precipitation_probability[index],
                weatherCode = hourly.weather_code[index]
            )
        }
    }

    fun getDailyWeather(response: WeatherResponse): List<DailyWeather> {
        val daily = response.daily

        return daily.time.indices.map { index ->
            DailyWeather(
                date = daily.time[index],
                maxTemperature = daily.temperature_2m_max[index],
                minTemperature = daily.temperature_2m_min[index],
                weatherCode = daily.weather_code[index],
                precipitationProbability =
                    daily.precipitation_probability_max[index]
            )
        }
    }

}
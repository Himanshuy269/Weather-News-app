package com.example.skypulse.Weather.data.model

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(
        val weather: com.example.skypulse.Weather.data.model.WeatherData,
        val hourlyWeather: List<com.example.skypulse.Weather.data.model.HourlyWeather> = emptyList(),
        val dailyWeather: List<com.example.skypulse.Weather.data.model.DailyWeather> = emptyList(),
        val isRefreshing: Boolean = false,
        val refreshError: String? = null
    ) : WeatherUiState
    data class Error(
        val message: String
    ) : WeatherUiState
}
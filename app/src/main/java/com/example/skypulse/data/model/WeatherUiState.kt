package com.example.skypulse.data.model

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(
        val weather: WeatherData,
        val hourlyWeather: List<HourlyWeather> = emptyList(),
        val dailyWeather: List<DailyWeather> = emptyList(),
        val isRefreshing: Boolean = false,
        val refreshError: String? = null
    ) : WeatherUiState
    data class Error(
        val message: String
    ) : WeatherUiState
}
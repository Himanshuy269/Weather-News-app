package com.example.skypulse.Weather.data.model

sealed interface CitySearchUiState {
    data object Idle : CitySearchUiState //User hasn't searched yet
    data object Loading : CitySearchUiState
    data class Success(
            val cities : List<com.example.skypulse.Weather.data.model.CityData>
            ) : CitySearchUiState
    data class Error(
        val message: String
    ) : CitySearchUiState
}
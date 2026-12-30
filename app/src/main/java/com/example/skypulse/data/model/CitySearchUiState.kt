package com.example.skypulse.data.model

sealed interface CitySearchUiState {
    data object Idle : CitySearchUiState //User hasn't searched yet
    data object Loading : CitySearchUiState
    data class Success(
            val cities : List<CityData>
            ) : CitySearchUiState
    data class Error(
        val message: String
    ) : CitySearchUiState
}
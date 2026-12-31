package com.example.skypulse.Weather.data.model

data class CityData(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String,
    val admin1: String? //State or administrative region
) //admin1 is nullable because the API might not return a state for every location.

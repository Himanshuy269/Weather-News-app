package com.example.skypulse.Weather.data.network

import com.example.skypulse.data.remote.WeatherApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java
import kotlin.getValue

private const val BASE_URL =
    "https://api.open-meteo.com/"
private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(GsonConverterFactory.create())
    .build()
object RetrofitInstance {
    val api: WeatherApiService by lazy {
        retrofit.create(WeatherApiService::class.java)
    }
}
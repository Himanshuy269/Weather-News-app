package com.example.skypulse.Weather.data.network

import com.example.skypulse.Weather.data.remote.GeocodingApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java

private const val BASE_URL =
    "https://geocoding-api.open-meteo.com/"
private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(GsonConverterFactory.create())
    .build()
object GeocodingRetrofitInstance {
    val api: GeocodingApiService by lazy {
        retrofit.create(GeocodingApiService::class.java)
    }
}
package com.example.a2024110518.data

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit 网络接口：Open-Meteo 实时天气 + 7 天预报。
 */
interface WeatherApi {

    @GET("v1/forecast")
    suspend fun getForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String,
        @Query("daily") daily: String,
        @Query("timezone") timezone: String,
        @Query("forecast_days") forecastDays: Int
    ): WeatherResponse
}

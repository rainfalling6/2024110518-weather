package com.example.a2024110518.data

import com.google.gson.annotations.SerializedName

/**
 * Open-Meteo 天气预报接口返回的数据结构。
 * 接口文档：https://open-meteo.com/en/docs
 */
data class WeatherResponse(
    @SerializedName("latitude") val latitude: Double? = null,
    @SerializedName("longitude") val longitude: Double? = null,
    @SerializedName("timezone") val timezone: String? = null,
    @SerializedName("current") val current: CurrentWeather? = null,
    @SerializedName("daily") val daily: DailyWeather? = null
)

data class CurrentWeather(
    @SerializedName("time") val time: String? = null,
    @SerializedName("temperature_2m") val temperature: Double? = null,
    @SerializedName("relative_humidity_2m") val humidity: Int? = null,
    @SerializedName("apparent_temperature") val apparentTemperature: Double? = null,
    @SerializedName("is_day") val isDay: Int? = null,
    @SerializedName("precipitation") val precipitation: Double? = null,
    @SerializedName("weather_code") val weatherCode: Int? = null,
    @SerializedName("pressure_msl") val pressure: Double? = null,
    @SerializedName("wind_speed_10m") val windSpeed: Double? = null,
    @SerializedName("wind_direction_10m") val windDirection: Double? = null
)

data class DailyWeather(
    @SerializedName("time") val dates: List<String>? = null,
    @SerializedName("weather_code") val weatherCodes: List<Int>? = null,
    @SerializedName("temperature_2m_max") val temperatureMax: List<Double>? = null,
    @SerializedName("temperature_2m_min") val temperatureMin: List<Double>? = null,
    @SerializedName("sunrise") val sunrise: List<String>? = null,
    @SerializedName("sunset") val sunset: List<String>? = null,
    @SerializedName("precipitation_probability_max") val precipitationProbability: List<Int>? = null,
    @SerializedName("uv_index_max") val uvIndex: List<Double>? = null
)

package com.example.a2024110518.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 天气数据仓库：封装 Retrofit 请求，并在 IO 线程中执行。
 */
class WeatherRepository {

    suspend fun getWeather(city: City): WeatherResponse = withContext(Dispatchers.IO) {
        RetrofitClient.weatherApi.getForecast(
            latitude = city.latitude,
            longitude = city.longitude,
            current = CURRENT_FIELDS,
            daily = DAILY_FIELDS,
            timezone = "auto",
            forecastDays = 7
        )
    }

    companion object {
        private const val CURRENT_FIELDS =
            "temperature_2m,relative_humidity_2m,apparent_temperature,is_day," +
                "precipitation,weather_code,pressure_msl,wind_speed_10m,wind_direction_10m"

        private const val DAILY_FIELDS =
            "weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset," +
                "precipitation_probability_max,uv_index_max"
    }
}

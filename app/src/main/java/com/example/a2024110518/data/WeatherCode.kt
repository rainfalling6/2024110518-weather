package com.example.a2024110518.data

import androidx.annotation.DrawableRes
import com.example.a2024110518.R

/**
 * WMO 天气代码 -> 中文描述 + 本地图标。
 */
data class WeatherInfo(
    val description: String,
    @DrawableRes val iconRes: Int
)

fun weatherInfo(code: Int?, isDay: Boolean = true): WeatherInfo = when (code) {
    0 -> WeatherInfo(
        description = if (isDay) "晴" else "晴夜",
        iconRes = if (isDay) R.drawable.ic_weather_sunny else R.drawable.ic_weather_night
    )
    1 -> WeatherInfo("晴间多云", if (isDay) R.drawable.ic_weather_partly_cloudy else R.drawable.ic_weather_night)
    2 -> WeatherInfo("多云", R.drawable.ic_weather_cloudy)
    3 -> WeatherInfo("阴", R.drawable.ic_weather_overcast)
    45, 48 -> WeatherInfo("雾", R.drawable.ic_weather_fog)
    51, 53, 55 -> WeatherInfo("毛毛雨", R.drawable.ic_weather_drizzle)
    56, 57 -> WeatherInfo("冻毛毛雨", R.drawable.ic_weather_drizzle)
    61 -> WeatherInfo("小雨", R.drawable.ic_weather_rain)
    63 -> WeatherInfo("中雨", R.drawable.ic_weather_rain)
    65 -> WeatherInfo("大雨", R.drawable.ic_weather_rain)
    66, 67 -> WeatherInfo("冻雨", R.drawable.ic_weather_rain)
    71 -> WeatherInfo("小雪", R.drawable.ic_weather_snow)
    73 -> WeatherInfo("中雪", R.drawable.ic_weather_snow)
    75 -> WeatherInfo("大雪", R.drawable.ic_weather_snow)
    77 -> WeatherInfo("雪粒", R.drawable.ic_weather_snow)
    80 -> WeatherInfo("阵雨", R.drawable.ic_weather_rain)
    81 -> WeatherInfo("强阵雨", R.drawable.ic_weather_rain)
    82 -> WeatherInfo("暴雨", R.drawable.ic_weather_rain)
    85, 86 -> WeatherInfo("阵雪", R.drawable.ic_weather_snow)
    95 -> WeatherInfo("雷阵雨", R.drawable.ic_weather_thunder)
    96, 99 -> WeatherInfo("雷阵雨伴冰雹", R.drawable.ic_weather_thunder)
    else -> WeatherInfo("未知", R.drawable.ic_weather_cloudy)
}

/** 把风向角度转换成中文方位。 */
fun windDirectionText(degrees: Double?): String {
    if (degrees == null) return ""
    val directions = listOf("北", "东北", "东", "东南", "南", "西南", "西", "西北")
    val index = ((degrees + 22.5) / 45.0).toInt() % 8
    return "${directions[index]}风"
}

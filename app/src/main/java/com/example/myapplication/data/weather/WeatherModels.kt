package com.example.myapplication.data.weather

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("current_weather") val currentWeather: CurrentWeather
)

data class CurrentWeather(
    @SerializedName("temperature") val temperature: Double,
    @SerializedName("weathercode") val weatherCode: Int,
    @SerializedName("windspeed") val windSpeed: Double
)

// WMO Weather interpretation codes (WW)
fun getWeatherDescription(code: Int): String {
    return when(code) {
        0 -> "맑음"
        1, 2, 3 -> "구름 많음"
        45, 48 -> "안개"
        51, 53, 55 -> "이슬비"
        61, 63, 65 -> "비"
        71, 73, 75 -> "눈"
        95, 96, 99 -> "뇌우"
        else -> "흐림"
    }
}

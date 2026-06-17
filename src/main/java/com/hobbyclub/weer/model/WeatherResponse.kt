package com.hobbyclub.weer.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("name") val name: String?,
    @SerializedName("sys") val sys: Sys?,
    @SerializedName("weather") val weather: List<Weather>?,
    @SerializedName("main") val main: Main?,
    @SerializedName("wind") val wind: Wind?,
    @SerializedName("cod") val cod: Int?
)

data class Sys(
    @SerializedName("country") val country: String?
)

data class Weather(
    @SerializedName("id") val id: Int?,
    @SerializedName("main") val main: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("icon") val icon: String?
)

data class Main(
    @SerializedName("temp") val temp: Double?,
    @SerializedName("feels_like") val feelsLike: Double?,
    @SerializedName("humidity") val humidity: Int?,
    @SerializedName("pressure") val pressure: Int?
)

data class Wind(
    @SerializedName("speed") val speed: Double?
)

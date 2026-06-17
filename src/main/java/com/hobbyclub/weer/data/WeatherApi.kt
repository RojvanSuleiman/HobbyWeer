package com.hobbyclub.weer.data

import com.hobbyclub.weer.model.WeatherResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenWeatherService {
    @GET("data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "nl"
    ): WeatherResponse
}

object WeatherApi {

    // Gratis OpenWeatherMap API-sleutel (free tier).
    // Aanmaken / verversen via: https://home.openweathermap.org/api_keys
    const val API_KEY: String = "623ccd582a89d964f217f079f12ca351"

    private const val BASE_URL = "https://api.openweathermap.org/"

    val service: OpenWeatherService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OpenWeatherService::class.java)
    }
}

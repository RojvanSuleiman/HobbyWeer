package com.hobbyclub.weer.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import coil.load
import com.hobbyclub.weer.R
import com.hobbyclub.weer.data.WeatherApi
import com.hobbyclub.weer.databinding.ActivityWeatherBinding
import com.hobbyclub.weer.model.WeatherResponse
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class WeatherActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSearch.setOnClickListener {
            val city = binding.editCity.text.toString().trim()
            if (city.isEmpty()) {
                showError("Vul een stad in om te zoeken.")
            } else {
                fetchWeather(city)
            }
        }

        binding.btnCredits.setOnClickListener {
            startActivity(Intent(this, CreditsActivity::class.java))
        }

        // Snelle keuzes
        binding.chipAmsterdam.setOnClickListener { fetchWeather("Amsterdam") }
        binding.chipRotterdam.setOnClickListener { fetchWeather("Rotterdam") }
        binding.chipDenHaag.setOnClickListener { fetchWeather("Den Haag") }
        binding.chipUtrecht.setOnClickListener { fetchWeather("Utrecht") }
        binding.chipGroningen.setOnClickListener { fetchWeather("Groningen") }

        showEmpty()
    }

    private fun fetchWeather(city: String) {
        binding.editCity.setText(city)
        showLoading()
        lifecycleScope.launch {
            try {
                val data = WeatherApi.service.getCurrentWeather(city, WeatherApi.API_KEY)
                renderWeather(data)
            } catch (e: retrofit2.HttpException) {
                if (e.code() == 404) {
                    showError("Stad niet gevonden. Controleer de spelling.")
                } else if (e.code() == 401) {
                    showError("API-sleutel ongeldig of nog niet geactiveerd (wacht ~2u).")
                } else {
                    showError("Kan weergegevens niet ophalen (${e.code()}).")
                }
            } catch (e: Exception) {
                showError("Geen internetverbinding of fout: ${e.message}")
            }
        }
    }

    private fun renderWeather(data: WeatherResponse) {
        binding.progress.visibility = View.GONE
        binding.emptyState.visibility = View.GONE
        binding.txtError.visibility = View.GONE
        binding.resultCard.visibility = View.VISIBLE

        val cityName = data.name ?: "?"
        val country = data.sys?.country?.let { ", $it" } ?: ""
        val temp = data.main?.temp?.roundToInt() ?: 0
        val feels = data.main?.feelsLike?.roundToInt() ?: 0
        val humidity = data.main?.humidity ?: 0
        val pressure = data.main?.pressure ?: 0
        val windKmh = ((data.wind?.speed ?: 0.0) * 3.6).roundToInt()
        val condition = data.weather?.firstOrNull()?.main ?: ""
        val desc = data.weather?.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: ""
        val iconCode = data.weather?.firstOrNull()?.icon ?: "01d"

        val rainy = condition.lowercase().let {
            it.contains("rain") || it.contains("drizzle") || it.contains("thunder")
        }

        binding.txtCity.text = "$cityName$country"
        binding.txtTemperature.text = "$temp°C"
        binding.txtDescription.text = desc
        binding.txtSummary.text =
            "Huidige temperatuur in $cityName is $temp graden Celsius."
        binding.txtFeels.text = "$feels°C"
        binding.txtWind.text = "$windKmh km/u"
        binding.txtHumidity.text = "$humidity%"
        binding.txtPressure.text = "$pressure hPa"

        if (rainy) {
            binding.txtRainStatus.text = "Het regent"
            binding.rainBadge.setBackgroundResource(R.drawable.bg_badge_rain)
            binding.imgRainIcon.setImageResource(R.drawable.ic_rain)
        } else {
            binding.txtRainStatus.text = "Het is droog"
            binding.rainBadge.setBackgroundResource(R.drawable.bg_badge_dry)
            binding.imgRainIcon.setImageResource(R.drawable.ic_sun)
        }

        // Officieel OpenWeatherMap icoon
        binding.imgWeatherIcon.load(
            "https://openweathermap.org/img/wn/${iconCode}@4x.png"
        )
    }

    private fun showLoading() {
        binding.progress.visibility = View.VISIBLE
        binding.resultCard.visibility = View.GONE
        binding.emptyState.visibility = View.GONE
        binding.txtError.visibility = View.GONE
    }

    private fun showEmpty() {
        binding.progress.visibility = View.GONE
        binding.resultCard.visibility = View.GONE
        binding.txtError.visibility = View.GONE
        binding.emptyState.visibility = View.VISIBLE
    }

    private fun showError(msg: String) {
        binding.progress.visibility = View.GONE
        binding.resultCard.visibility = View.GONE
        binding.emptyState.visibility = View.GONE
        binding.txtError.text = msg
        binding.txtError.visibility = View.VISIBLE
    }
}

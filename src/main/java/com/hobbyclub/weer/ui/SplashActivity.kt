package com.hobbyclub.weer.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.hobbyclub.weer.data.UserStore

/**
 * Beslist bij opstarten of we naar het Inlogscherm of het Weerscherm gaan.
 */
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = UserStore(this)
        val target = if (store.isLoggedIn()) {
            WeatherActivity::class.java
        } else {
            LoginActivity::class.java
        }
        startActivity(Intent(this, target))
        finish()
    }
}

package com.hobbyclub.weer.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.hobbyclub.weer.data.UserStore
import com.hobbyclub.weer.databinding.ActivityCreditsBinding

class CreditsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreditsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreditsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val store = UserStore(this)
        binding.txtEmail.text = store.currentSession() ?: "-"

        binding.btnBack.setOnClickListener { finish() }

        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Uitloggen")
                .setMessage("Weet je zeker dat je wilt uitloggen?")
                .setNegativeButton("Annuleer", null)
                .setPositiveButton("Uitloggen") { _, _ ->
                    store.logout()
                    val intent = Intent(this, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    startActivity(intent)
                    finish()
                }
                .show()
        }
    }
}

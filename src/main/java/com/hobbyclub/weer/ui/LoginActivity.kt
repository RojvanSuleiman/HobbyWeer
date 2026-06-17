package com.hobbyclub.weer.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.hobbyclub.weer.data.UserStore
import com.hobbyclub.weer.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var userStore: UserStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        userStore = UserStore(this)

        binding.btnLogin.setOnClickListener { performLogin() }
        binding.txtGoRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun performLogin() {
        binding.txtError.visibility = View.GONE
        val email = binding.editEmail.text.toString()
        val password = binding.editPassword.text.toString()
        val res = userStore.login(email, password)
        if (res.success) {
            startActivity(Intent(this, WeatherActivity::class.java))
            finish()
        } else {
            binding.txtError.text = res.message
            binding.txtError.visibility = View.VISIBLE
        }
    }
}

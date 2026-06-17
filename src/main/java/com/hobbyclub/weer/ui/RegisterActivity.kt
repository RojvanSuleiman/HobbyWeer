package com.hobbyclub.weer.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.hobbyclub.weer.data.UserStore
import com.hobbyclub.weer.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var userStore: UserStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        userStore = UserStore(this)

        binding.btnRegister.setOnClickListener { performRegister() }
        binding.txtGoLogin.setOnClickListener { finish() }
    }

    private fun performRegister() {
        binding.txtError.visibility = View.GONE
        val email = binding.editEmail.text.toString()
        val password = binding.editPassword.text.toString()
        val confirm = binding.editConfirm.text.toString()

        if (password != confirm) {
            binding.txtError.text = "Wachtwoorden komen niet overeen."
            binding.txtError.visibility = View.VISIBLE
            return
        }

        val res = userStore.register(email, password)
        if (res.success) {
            startActivity(
                Intent(this, WeatherActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
            )
            finish()
        } else {
            binding.txtError.text = res.message
            binding.txtError.visibility = View.VISIBLE
        }
    }
}

package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.example.loginapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.etEmail.addTextChangedListener {
            validateInputs()
        }

        binding.etPassword.addTextChangedListener {
            validateInputs()
        }

        binding.btnLogin.setOnClickListener {
            performLogin()
        }
    }

    private fun validateInputs() {
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()

        val isEmailValid = LoginValidator.isValidEmail(email)
        val isPasswordValid = LoginValidator.isValidPassword(password)

        // Email error message
        if (email.isNotEmpty() && !isEmailValid) {
            binding.tilEmail.error = getString(R.string.error_invalid_email)
        } else {
            binding.tilEmail.error = null
        }

        // Password error message
        if (password.isNotEmpty() && !isPasswordValid) {
            binding.tilPassword.error = getString(R.string.error_invalid_password)
        } else {
            binding.tilPassword.error = null
        }

        // Enable button only if both are valid
        binding.btnLogin.isEnabled = isEmailValid && isPasswordValid
    }

    private fun performLogin() {
        // Show loading indicator
        binding.btnLogin.text = ""
        binding.progressBar.visibility = View.VISIBLE
        binding.btnLogin.isEnabled = false

        // Simulate network delay of 1 second
        Handler(Looper.getMainLooper()).postDelayed({
            binding.progressBar.visibility = View.GONE
            binding.btnLogin.text = getString(R.string.login)
            binding.btnLogin.isEnabled = true
            
            // Show success message
            binding.tvSuccessMessage.visibility = View.VISIBLE

            // Navigate to HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish() // Optional: Finish MainActivity so user can't go back to login
        }, 1000)
    }
}

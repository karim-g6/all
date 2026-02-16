package com.example.ba2a

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.example.ba2a.databinding.ActivityLoginBinding



class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text?.toString()?.trim().orEmpty()
            val password = binding.etPassword.text?.toString().orEmpty()

            if (email.isEmpty() || password.isEmpty()) {
                Snackbar.make(binding.root, "Please enter email and password.", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: authenticate user here (API/Firebase/etc.)

            // On success, navigate to LandingActivity
            startActivity(Intent(this, LandingActivity::class.java))
            finish()
        }

        binding.btnGoToSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }
}

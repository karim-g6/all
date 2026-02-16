package com.example.ba2a

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.example.ba2a.databinding.ActivitySignUpBinding

class SignUpActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignUp.setOnClickListener {
            val name = binding.etName.text?.toString()?.trim().orEmpty()
            val email = binding.etEmail.text?.toString()?.trim().orEmpty()
            val password = binding.etPassword.text?.toString().orEmpty()

            if (name.isEmpty() || email.isEmpty() || password.length < 6) {
                Snackbar.make(
                    binding.root,
                    "Enter name, valid email, and 6+ char password.",
                    Snackbar.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // TODO: create account here (API/Firebase/etc.)

            // On success, navigate to LandingActivity and clear back stack
            startActivity(Intent(this, LandingActivity::class.java))
            finishAffinity()


            binding.btnGoToLogin.setOnClickListener {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }
    }
}

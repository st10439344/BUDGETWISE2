package com.example.budgetwise.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.budgetwise.R

/**
 * LoginActivity
 * This activity handles user authentication for the BudgetWise application.
 * It validates user input and navigates to the Dashboard upon successful login.
 (Android Developers, 2024):
 * Android Developers. (2024). Activity lifecycle and Intents.
 * Available at: https://developer.android.com/guide/components/activities
 */
class LoginActivity : AppCompatActivity() {

    // UI components for login screen
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Linking the activity to its XML layout file
        setContentView(R.layout.activity_login)

        // Initialising UI elements from XML layout
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvRegister = findViewById(R.id.tvRegister)

        // Event handling: Login button click event
        btnLogin.setOnClickListener {

            // Retrieve and clean user input
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Input validation: ensure fields are not empty
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter username and password",
                    Toast.LENGTH_SHORT
                ).show()
            } else {

                // Feedback to user upon successful login validation
                Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                // Navigation to DashboardActivity with username passed via Intent
                startActivity(
                    Intent(this, DashboardActivity::class.java).apply {
                        putExtra("username", username)
                    }
                )

                // Close LoginActivity so user cannot go back to it
                finish()
            }
        }

        // Event handling: Navigate user to registration screen
        tvRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }
    }
}
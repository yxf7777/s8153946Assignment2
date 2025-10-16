package com.example.s8153946assignment2.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.s8153946assignment2.databinding.ActivityLoginBinding
import com.example.s8153946assignment2.ui.dashboard.DashboardActivity
import com.example.s8153946assignment2.util.Resource
import dagger.hilt.android.AndroidEntryPoint

// 🧠 LoginActivity
// This activity is responsible for handling the login screen.
// It connects user input (name + ID) with the ViewModel, observes login results,
// and navigates to DashboardActivity if login is successful.

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    // View binding for accessing XML components
    private lateinit var binding: ActivityLoginBinding

    // Connects this Activity to the ViewModel (with Hilt injection)
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout (activity_login.xml)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🎯 Step 1: Handle login button click
        binding.btnLogin.setOnClickListener {
            val username = binding.etName.text.toString().trim()
            val password = binding.etId.text.toString().trim()

            // Call ViewModel to handle login logic
            viewModel.login(username = username, password = password)
        }

        // 🎯 Step 2: Observe ViewModel for login state changes
        viewModel.loginState.observe(this) { state ->
            when (state) {

                // When logging in, show loading animation
                is Resource.Loading -> binding.progress.visibility = View.VISIBLE

                // When login success, go to DashboardActivity
                is Resource.Success -> {
                    binding.progress.visibility = View.GONE
                    val intent = Intent(this, DashboardActivity::class.java)
                    intent.putExtra("keypass", "movies") // Send the keypass for API
                    startActivity(intent)
                }

                // When login fails, show a Toast message
                is Resource.Error -> {
                    binding.progress.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

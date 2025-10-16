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
// chore: add header comment for git demo (no functional change)

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val username = binding.etName.text.toString().trim()
            val password = binding.etId.text.toString().trim()

            viewModel.login(username = username, password = password)
        }

        viewModel.loginState.observe(this) { state ->
            when (state) {
                is Resource.Loading -> binding.progress.visibility = View.VISIBLE
                is Resource.Success -> {
                    binding.progress.visibility = View.GONE
                    val intent = Intent(this, DashboardActivity::class.java)
                    intent.putExtra("keypass", "movies") // 这里固定传 keypass 即可
                    startActivity(intent)
                }
                is Resource.Error -> {
                    binding.progress.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

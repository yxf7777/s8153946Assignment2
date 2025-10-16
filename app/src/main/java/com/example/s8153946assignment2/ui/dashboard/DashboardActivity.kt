package com.example.s8153946assignment2.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.s8153946assignment2.data.model.Movie
import com.example.s8153946assignment2.databinding.ActivityDashboardBinding
import com.example.s8153946assignment2.ui.detail.DetailActivity
import com.example.s8153946assignment2.util.Resource
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val keypass = intent.getStringExtra("keypass") ?: "movies"

        viewModel.loadMovies(keypass)
        viewModel.movies.observe(this) { state ->
            when (state) {
                is Resource.Loading -> binding.progress.visibility = View.VISIBLE
                is Resource.Success -> {
                    binding.progress.visibility = View.GONE
                    val adapter = MovieAdapter(state.data) { selectedMovie ->
                        openDetail(selectedMovie)
                    }
                    binding.recycler.layoutManager = LinearLayoutManager(this)
                    binding.recycler.adapter = adapter
                }
                is Resource.Error -> {
                    binding.progress.visibility = View.GONE
                    binding.tvEmpty.text = state.message
                    binding.tvEmpty.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun openDetail(movie: Movie) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("movie", movie)
        startActivity(intent)
    }
}

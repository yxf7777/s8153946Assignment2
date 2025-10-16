package com.example.s8153946assignment2.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.s8153946assignment2.data.model.Movie
import com.example.s8153946assignment2.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 获取传递的电影对象
        val movie = intent.getParcelableExtra<Movie>("movie")

        // 填充页面数据
        movie?.let {
            binding.tvTitle.text = it.title
            binding.tvDirector.text = it.director
            binding.tvGenre.text = it.genre
            binding.tvYear.text = it.releaseYear.toString()
            binding.tvDescription.text = it.description
        }

        // 返回按钮
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}

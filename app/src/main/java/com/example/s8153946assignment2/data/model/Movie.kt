package com.example.s8153946assignment2.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Movie(
    val title: String,
    val director: String,
    val genre: String,
    val releaseYear: Int,
    val description: String
) : Parcelable

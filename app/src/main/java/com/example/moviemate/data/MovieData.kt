package com.example.moviemate.data

import java.util.Date

data class MovieData(
    val title: String?,
    val year: Int,
    val seen: Boolean = false,
    val rating: Int = 1
)

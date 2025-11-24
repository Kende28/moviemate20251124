package com.example.moviemate.data

import android.content.Context

object MovieRepository {

    private const val PREF_NAME = "movie_storage"
    private const val COUNT_KEY = "movie_count"

    fun loadMovies(context: Context): MutableList<MovieData> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val count = prefs.getInt(COUNT_KEY, 0)

        val movies = mutableListOf<MovieData>()

        for (i in 1..count) {
            val title = prefs.getString("movie_${i}_title", null) ?: continue
            val year = prefs.getInt("movie_${i}_year", 0)
            val seen = prefs.getBoolean("movie_${i}_seen", false)
            val rating = prefs.getInt("movie_${i}_rating", 3)

            movies.add(MovieData(title, year, seen, rating))
        }

        return movies
    }

    fun saveMovies(context: Context, movies: List<MovieData>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val edit = prefs.edit()

        edit.clear()

        edit.putInt(COUNT_KEY, movies.size)

        movies.forEachIndexed { index, movie ->
            edit.putString("movie_${index}_title", movie.title)
            edit.putInt("movie_${index}_year", movie.year)
            edit.putBoolean("movie_${index}_seen", movie.seen)
            edit.putInt("movie_${index}_rating", movie.rating)
        }

        edit.apply()
    }

    fun addMovie(context: Context, movie: MovieData) {
        val list = loadMovies(context)
        list.add(movie)
        saveMovies(context, list)
    }
}
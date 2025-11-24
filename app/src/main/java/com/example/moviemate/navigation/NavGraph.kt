package com.example.moviemate.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.moviemate.data.MovieRepository
import com.example.moviemate.ui.screens.AddMovieScreen
import com.example.moviemate.ui.screens.HomeScreen
import com.example.moviemate.ui.screens.MovieDetailScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController();
    val context = LocalContext.current
    val movie = MovieRepository.loadMovies(context)

    NavHost(navController, startDestination = "home") {
        composable("home") { HomeScreen(navController)}
        composable("addMovieScreen") { AddMovieScreen() }
        composable("movieDetailScreen") { MovieDetailScreen(navController) }
    }
}
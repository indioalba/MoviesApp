package com.indioalba.moviesapp.ui

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import com.indioalba.moviesapp.ui.screens.detail.DetailScreen
import com.indioalba.moviesapp.ui.screens.detail.DetailViewModel
import com.indioalba.moviesapp.ui.theme.MoviesAppTheme

class DetailActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val movieId = intent.getIntExtra("movie_id", -1)

        enableEdgeToEdge()
        setContent {
            DetailScreen(
                vm = DetailViewModel(movieId = movieId),
                onBack = {
                    finish()
                }
            )
        }
    }
}
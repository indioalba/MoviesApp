package com.indioalba.moviesapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import com.indioalba.moviesapp.data.Movie
import com.indioalba.moviesapp.ui.DetailActivity
import com.indioalba.moviesapp.ui.screens.home.HomeScreen
import com.indioalba.moviesapp.ui.theme.MoviesAppTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesAppTheme {
                Surface {
                    HomeScreen(
                        onMovieClick = { movie ->
                            navigateToDetailScreen(movie)
                        })
                }
            }
        }
    }

    private fun navigateToDetailScreen(movie: Movie) {
        // let´s navigate to DetailActivity
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("movie_id", movie.id)
        startActivity(intent)
    }
}

package com.indioalba.moviesapp.ui.screens.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indioalba.moviesapp.data.Movie
import com.indioalba.moviesapp.data.MoviesRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class DetailViewModel(val movieId: Int) : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val errorMessage: String? = null,
        val movie: Movie? = null
    )

    var state by mutableStateOf(UiState())
        private set

    val moviesRepository = MoviesRepository()

    init {
        viewModelScope.launch {
            state = UiState(isLoading = true)
            state = UiState(movie = moviesRepository.fetchMovieDetails(movieId = movieId))
        }
    }
}


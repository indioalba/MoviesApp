package com.indioalba.moviesapp.ui.screens.detail

import androidx.lifecycle.ViewModel
import com.indioalba.moviesapp.data.Movie

class DetailViewModel : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val errorMessage: String? = null,
        val movie: Movie? = null
    )
}


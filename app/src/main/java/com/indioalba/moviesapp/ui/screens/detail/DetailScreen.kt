package com.indioalba.moviesapp.ui.screens.detail

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.indioalba.moviesapp.ui.screens.Screen
import com.indioalba.moviesapp.ui.screens.utils.MoviesLoader

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DetailScreen(vm: DetailViewModel, onBack: () -> Unit) {

    val state = vm.state

    Screen {
        val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
        Scaffold(
            topBar = {
                MoviesTopAppBar(state.movie?.title, scrollBehavior, onBack)
            },
            modifier = Modifier
                .fillMaxSize()
        ) { innerPadding ->
            if (state.isLoading) {
                MoviesLoader(innerPadding)
            } else if (state.movie != null) {
                MovieDetail(state.movie)
            }
        }
    }
}
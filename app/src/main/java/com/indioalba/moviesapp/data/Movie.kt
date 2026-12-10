package com.indioalba.moviesapp.data

import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val id: Int,
    val title: String,
    val description: String,
    val poster: String,
    val releaseDate: String,
    val backdropPath: String?,
    val originalTitle: String,
    val originalLanguage: String,
    val voteAverage: Double,
    val popularity: Double,
)
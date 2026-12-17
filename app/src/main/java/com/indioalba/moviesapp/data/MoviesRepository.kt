package com.indioalba.moviesapp.data

class MoviesRepository {

    suspend fun fetchPopularMovies(): List<Movie> =
        MoviesClient.service.listPopularMovies("US")
            .results
            .map { remoteMovie ->
                remoteMovie.toDomainMovie()
            }

    suspend fun fetchMovieDetails(movieId: Int): Movie =
        MoviesClient.service.movieDetail(movieId)
            .toDomainMovie()
}

private fun RemoteMovie.toDomainMovie(): Movie = Movie(
    id = id,
    title = title,
    description = overview,
    poster = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" } ?: "",
    releaseDate = releaseDate,
    backdrop = backdropPath?.let { "https://image.tmdb.org/t/p/w500$it" } ?: "",
    originalTitle = originalTitle,
    originalLanguage = originalLanguage,
    voteAverage = voteAverage,
    popularity = popularity,
)
package com.indioalba.moviesapp.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface MoviesService {

    // https://developer.themoviedb.org/reference/discover-movie
    @GET("discover/movie?sort_by=popularity.desc")
    suspend fun listPopularMovies(
        @Query("region") region: String
    ): RemoteResult

    @GET("movie/{movie_id}")
    suspend fun movieDetail(
        @Path("movie_id") movieId : Int,
    ): RemoteMovie
}
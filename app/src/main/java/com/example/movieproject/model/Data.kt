package com.example.movieproject.model


import com.google.gson.annotations.SerializedName

data class Data(
    @SerializedName("adult")
    val adult: Int?,
    @SerializedName("backdrop_path")
    val backdropPath: String?,
    @SerializedName("casts")
    val casts: List<Cast?>?,
    @SerializedName("created_at")
    val createdAt: Any?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("movie_id")
    val movieId: Int?,
    @SerializedName("original_language")
    val originalLanguage: String?,
    @SerializedName("original_title")
    val originalTitle: String?,
    @SerializedName("overview")
    val overview: String?,
    @SerializedName("popularity")
    val popularity: Double?,
    @SerializedName("poster_path")
    val posterPath: String?,
    @SerializedName("release_date")
    val releaseDate: String?,
    @SerializedName("updated_at")
    val updatedAt: Any?,
    @SerializedName("vote_average")
    val voteAverage: Double?,
    @SerializedName("vote_count")
    val voteCount: Int?
)
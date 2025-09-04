package com.example.movieproject.model


import com.google.gson.annotations.SerializedName

data class Cast(
    @SerializedName("character")
    val character: String?,
    @SerializedName("created_at")
    val createdAt: Any?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("movie_id")
    val movieId: Int?,
    @SerializedName("name")
    val name: String?,
    @SerializedName("original_name")
    val originalName: String?,
    @SerializedName("popularity")
    val popularity: String?,
    @SerializedName("profile_path")
    val profilePath: String?,
    @SerializedName("updated_at")
    val updatedAt: Any?
)
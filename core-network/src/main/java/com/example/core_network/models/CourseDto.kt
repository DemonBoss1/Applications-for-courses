package com.example.core_network.models

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CourseDto(
    @Json(name = "id") val id: Int,
    @Json(name = "title") val title: String,
    @Json(name = "text") val description: String,
    @Json(name = "price") val price: String,
    @Json(name = "rate") val rating: String,
    @Json(name = "startDate") val startDate: String,
    @Json(name = "hasLike") val isFavorite: Boolean,
    @Json(name = "publishDate") val publishDate: String
)

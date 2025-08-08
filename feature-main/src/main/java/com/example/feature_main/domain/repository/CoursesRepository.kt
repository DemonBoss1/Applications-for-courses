package com.example.feature_main.domain.repository

import com.example.core_network.models.Course

internal interface CoursesRepository {
    suspend fun getCourses(): List<Course>
    suspend fun toggleFavorite(course: Course)
    suspend fun getFavoriteCourses(): List<Course>
}
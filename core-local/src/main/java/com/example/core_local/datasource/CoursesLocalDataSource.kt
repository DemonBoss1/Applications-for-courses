package com.example.core_local.datasource

import com.example.core_local.db.entities.FavoriteCourseEntity
import com.example.core_network.models.Course

interface CoursesLocalDataSource {
    suspend fun getFavoriteCourseIds(): List<Int>
    suspend fun toggleFavorite(course: Course)
    suspend fun syncWithLocalFavorites(remoteCourses: List<Course>): List<Course>
    suspend fun getFavoriteCourses(): List<FavoriteCourseEntity>
}

package com.example.feature_main.data

import com.example.core_local.datasource.CoursesLocalDataSource
import com.example.core_network.datasources.CoursesRemoteDataSource
import com.example.core_network.models.Course
import com.example.feature_main.domain.repository.CoursesRepository
import jakarta.inject.Inject

internal class CoursesRepositoryImpl @Inject constructor(
    private val remoteDataSource: CoursesRemoteDataSource,
    private val localDataSource: CoursesLocalDataSource
) : CoursesRepository {

    override suspend fun getCourses(): List<Course> {
        val remoteCourses = remoteDataSource.getCourses()
        return localDataSource.syncWithLocalFavorites(remoteCourses)
    }

    override suspend fun getFavoriteCourses(): List<Course> {
        return localDataSource.getFavoriteCourses().map { Course(
            id = it.courseId,
            title = it.title,
            text = it.text,
            price = it.price,
            rate = it.rate,
            startDate = it.startDate,
            hasLike = it.hasLike,
            publishDate = it.publishDate
        ) }
    }

    override suspend fun toggleFavorite(course: Course) {
        localDataSource.toggleFavorite(course)
    }
}
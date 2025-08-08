package com.example.core_network.datasources

import com.example.core_network.api.CourseApi
import com.example.core_network.models.Course
import com.example.core_network.models.CourseDto
import jakarta.inject.Inject

interface CoursesRemoteDataSource {
    suspend fun getCourses(): List<Course>
}

internal class CoursesRemoteDataSourceImpl @Inject constructor(
    private val api: CourseApi
) : CoursesRemoteDataSource {

    override suspend fun getCourses(): List<Course> = api.getCourses().courses.map { it.toDomain() }
}

internal fun CourseDto.toDomain(): Course {
    return Course(
        id = this.id.toInt(),
        title = this.title,
        text = this.description,
        price = this.price,
        rate = this.rating,
        startDate = this.startDate,
        hasLike = this.isFavorite,
        publishDate = publishDate
    )
}
package com.example.core_local.datasource

import com.example.core_local.db.dao.FavoritesDao
import com.example.core_local.db.entities.FavoriteCourseEntity
import com.example.core_network.models.Course
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CoursesLocalDataSourceImpl @Inject constructor(
    private val dao: FavoritesDao
) : CoursesLocalDataSource {

    override suspend fun getFavoriteCourseIds(): List<Int> {
        return dao.getFavoriteCourseIds()
    }

    override suspend fun getFavoriteCourses(): List<FavoriteCourseEntity> {
        return dao.getFavoriteCourses()
    }

    override suspend fun toggleFavorite(course: Course) {
        if (dao.isCourseFavorite(course.id)) {
            dao.removeFavorite(FavoriteCourseEntity(
                course.id,
                title = course.title,
                text = course.text,
                price = course.price,
                rate = course.rate,
                startDate = course.startDate,
                hasLike = !course.hasLike,
                publishDate = course.publishDate,
            ))
        } else {
            dao.addFavorite(FavoriteCourseEntity(
                course.id,
                title = course.title,
                text = course.text,
                price = course.price,
                rate = course.rate,
                startDate = course.startDate,
                hasLike = !course.hasLike,
                publishDate = course.publishDate,
            ))
        }
    }

    override suspend fun syncWithLocalFavorites(remoteCourses: List<Course>): List<Course> {
        val favoriteIds = dao.getFavoriteCourseIds().toSet()
        return remoteCourses.map { course ->
            course.copy(hasLike = favoriteIds.contains(course.id))
        }
    }
}
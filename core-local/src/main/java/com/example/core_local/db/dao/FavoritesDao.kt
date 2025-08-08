package com.example.core_local.db.dao

import androidx.room.*
import com.example.core_local.db.entities.FavoriteCourseEntity

@Dao
interface FavoritesDao {
    @Query("SELECT courseId FROM favorite_courses")
    suspend fun getFavoriteCourseIds(): List<Int>

    @Query("SELECT * FROM favorite_courses")
    suspend fun getFavoriteCourses(): List<FavoriteCourseEntity>

    @Query("SELECT COUNT(*) FROM favorite_courses WHERE courseId = :courseId")
    suspend fun isCourseFavorite(courseId: Int): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(course: FavoriteCourseEntity)

    @Delete
    suspend fun removeFavorite(course: FavoriteCourseEntity)
}

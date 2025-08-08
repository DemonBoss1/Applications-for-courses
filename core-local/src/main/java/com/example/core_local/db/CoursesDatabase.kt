package com.example.core_local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.core_local.db.dao.FavoritesDao
import com.example.core_local.db.entities.FavoriteCourseEntity

@Database(
    entities = [FavoriteCourseEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CoursesDatabase : RoomDatabase() {
    abstract fun favoritesDao(): FavoritesDao
}
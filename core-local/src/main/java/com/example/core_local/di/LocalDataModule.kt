package com.example.core_local.di

import android.content.Context
import androidx.room.Room
import com.example.core_local.datasource.CoursesLocalDataSource
import com.example.core_local.datasource.CoursesLocalDataSourceImpl
import com.example.core_local.db.CoursesDatabase
import com.example.core_local.db.dao.FavoritesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalDataModule {

    @Provides
    @Singleton
    fun provideCoursesDatabase(@ApplicationContext context: Context): CoursesDatabase {
        return Room.databaseBuilder(
            context,
            CoursesDatabase::class.java,
            "courses.db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideFavoritesDao(database: CoursesDatabase): FavoritesDao {
        return database.favoritesDao()
    }

    @Provides
    @Singleton
    internal fun provideCoursesRemoteDataSource(
        dao: FavoritesDao
    ): CoursesLocalDataSource {
        return CoursesLocalDataSourceImpl(dao)
    }
}
package com.example.feature_main.di

import com.example.core_local.datasource.CoursesLocalDataSource
import com.example.core_network.datasources.CoursesRemoteDataSource
import com.example.feature_main.data.CoursesRepositoryImpl
import com.example.feature_main.domain.GetCoursesUseCase
import com.example.feature_main.domain.ToggleFavoriteUseCase
import com.example.feature_main.domain.repository.CoursesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MainFeatureModule {
    @Provides
    @Singleton
    internal fun provideCoursesRepository(
        remoteDataSource: CoursesRemoteDataSource,
        localDataSource: CoursesLocalDataSource
    ): CoursesRepository {
        return CoursesRepositoryImpl(remoteDataSource, localDataSource)
    }

    @Provides
    internal fun provideGetCoursesUseCase(repository: CoursesRepository): GetCoursesUseCase {
        return GetCoursesUseCase(repository)
    }

    @Provides
    internal fun provideToggleFavoriteUseCase(repository: CoursesRepository): ToggleFavoriteUseCase {
        return ToggleFavoriteUseCase(repository)
    }
}
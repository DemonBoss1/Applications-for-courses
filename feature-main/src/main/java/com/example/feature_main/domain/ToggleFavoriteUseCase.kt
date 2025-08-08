package com.example.feature_main.domain

import com.example.core_network.models.Course
import com.example.feature_main.domain.repository.CoursesRepository
import javax.inject.Inject

internal class ToggleFavoriteUseCase @Inject constructor(
    private val repository: CoursesRepository
) {
    suspend operator fun invoke(course: Course) {
        repository.toggleFavorite(course)
    }
}
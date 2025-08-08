package com.example.feature_main.ui.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_network.models.Course
import com.example.feature_main.domain.GetCoursesUseCase
import com.example.feature_main.domain.GetFavoriteUseCase
import com.example.feature_main.domain.ToggleFavoriteUseCase
import com.example.feature_main.domain.model.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class FavoriteViewModel @Inject constructor(
    private val getFavoriteUseCase: GetFavoriteUseCase,
) : ViewModel() {
    private val _courses = MutableStateFlow<UiState<List<Course>>>(UiState.Loading)
    val courses: StateFlow<UiState<List<Course>>> = _courses

    fun loadCourses() {
        viewModelScope.launch {
            _courses.value = UiState.Loading
            try {
                val result = getFavoriteUseCase()
                _courses.value = UiState.Success(result)
            } catch (e: Exception) {
                _courses.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}

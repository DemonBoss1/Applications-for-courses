//package com.example.feature_main
//
//import com.example.feature_main.domain.GetCoursesUseCase
//import com.example.feature_main.domain.ToggleFavoriteUseCase
//import com.example.feature_main.ui.MainViewModel
//import junit.framework.TestCase.assertEquals
//import junit.framework.TestCase.assertTrue
//import kotlinx.coroutines.ExperimentalCoroutinesApi
//import kotlinx.coroutines.test.runTest
//import org.junit.Before
//import org.junit.Test
//import org.mockito.Mockito.mock
//
//@OptIn(ExperimentalCoroutinesApi::class)
//class MainViewModelTest {
//    private lateinit var viewModel: MainViewModel
//    private val getCoursesUseCase = mock<GetCoursesUseCase>()
//    private val toggleFavoriteUseCase = mock<ToggleFavoriteUseCase>()
//
//    @Before
//    fun setup() {
//        viewModel = MainViewModel(getCoursesUseCase, toggleFavoriteUseCase)
//    }
//
//    @Test
//    fun `loadCourses should emit success state`() = runTest {
//        val testCourses = listOf(
//            Course(id = 1, title = "Test", hasLike = false)
//        )
//        coEvery { getCoursesUseCase() } returns testCourses
//
//        viewModel.loadCourses()
//
//        viewModel.courses.test {
//            assertTrue(awaitItem() is UiState.Loading)
//            val result = awaitItem()
//            assertTrue(result is UiState.Success)
//            assertEquals(testCourses, (result as UiState.Success).data)
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//}
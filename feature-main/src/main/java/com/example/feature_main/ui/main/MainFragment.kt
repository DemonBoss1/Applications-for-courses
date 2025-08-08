package com.example.feature_main.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.core_network.models.Course
import com.example.feature.main.databinding.FragmentMainBinding
import com.example.feature_main.domain.model.UiState
import com.example.feature_main.ui.main.MainViewModel
import com.example.feature_main.ui.adapter.CoursesAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Locale

@AndroidEntryPoint
class MainFragment : Fragment() {
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding
    private val viewModel: MainViewModel by viewModels()

    private var isSortedDescending = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        setupSortButton()
        viewModel.loadCourses()
    }

    private fun setupSortButton() {
        binding?.sortButton?.setOnClickListener {
            isSortedDescending = !isSortedDescending
            sortCoursesByPublishDate()
        }
    }

    private fun sortCoursesByPublishDate() {
        val currentState = viewModel.courses.value
        if (currentState is UiState.Success) {
            val sortedList = if (isSortedDescending) {
                currentState.data.sortedByDescending { parseDate(it.publishDate) }
            } else {
                currentState.data.sortedBy { parseDate(it.publishDate) }
            }
            (binding?.coursesRecyclerView?.adapter as? CoursesAdapter)?.updateData(sortedList)
        }
    }

    private fun parseDate(dateString: String): Long {
        return try {
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateString)?.time ?: 0L
        } catch (e: Exception) {
            0L
        }
    }

    private fun setupRecyclerView() {
        binding?.coursesRecyclerView?.apply {
            adapter = CoursesAdapter(
                onItemClick = { course -> handleItemClick(course) },
                onFavoriteClick = { course -> viewModel.toggleFavorite(course) }
            )
            layoutManager = LinearLayoutManager(activity)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.courses.collect { state ->
                binding?.apply {
                when (state) {
                    is UiState.Loading ->
                        progressBar.visibility = View.VISIBLE

                    is UiState.Success -> {
                        progressBar.visibility = View.GONE
                        withContext(Dispatchers.Main) {
                            (coursesRecyclerView.adapter as? CoursesAdapter)?.apply {
                                updateData(state.data)
                            }
                        }
                    }

                    is UiState.Error -> {
                        progressBar.visibility = View.GONE
                        Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    }
                }
                }
            }
        }
    }

    private fun handleItemClick(course: Course) {
        // Обработка клика
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
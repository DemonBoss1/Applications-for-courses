package com.example.feature_main.ui.favorite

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
import com.example.feature.main.R
import com.example.feature.main.databinding.FragmentFavoriteBinding
import com.example.feature.main.databinding.FragmentMainBinding
import com.example.feature_main.domain.model.UiState
import com.example.feature_main.ui.adapter.CoursesAdapter
import com.example.feature_main.ui.main.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.getValue

@AndroidEntryPoint
class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding

    private val viewModel: FavoriteViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        viewModel.loadCourses()
    }

    private fun setupRecyclerView() {
        binding?.favoriteRecyclerView?.apply {
            adapter = CoursesAdapter(
                onItemClick = { course -> handleItemClick(course) },
                onFavoriteClick = { }
            )
            layoutManager = LinearLayoutManager(activity)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.courses.collect { state ->
                binding?.apply {
                    when (state) {
                        is UiState.Loading -> {                        }

                        is UiState.Success -> {
                            withContext(Dispatchers.Main) {
                                (favoriteRecyclerView.adapter as? CoursesAdapter)?.apply {
                                    updateData(state.data)
                                }
                            }
                        }

                        is UiState.Error -> {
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
}
package com.example.feature_main.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.feature.main.databinding.ItemCourseBinding
import com.example.core_network.models.Course
import com.hannesdorfmann.adapterdelegates4.AdapterDelegate
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter

internal class CoursesAdapter(
    private val onItemClick: (Course) -> Unit,
    private val onFavoriteClick: (Course) -> Unit
) : ListDelegationAdapter<List<Course>>() {

    init {
        delegatesManager.addDelegate(courseDelegate())
    }

    private fun courseDelegate() = object : AdapterDelegate<List<Course>>() {
        override fun isForViewType(items: List<Course>, position: Int): Boolean = true

        override fun onCreateViewHolder(parent: ViewGroup): RecyclerView.ViewHolder {
            return CourseViewHolder(
                ItemCourseBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                ),
                onItemClick,
                onFavoriteClick
            )
        }

        override fun onBindViewHolder(
            items: List<Course>,
            position: Int,
            holder: RecyclerView.ViewHolder,
            payloads: MutableList<Any>
        ) {
            (holder as CourseViewHolder).bind(items[position])
        }
    }
    fun updateData(newItems: List<Course>) {
        val diffCallback = CourseDiffCallback(items ?: emptyList(), newItems)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        items = newItems
        diffResult.dispatchUpdatesTo(this)
    }
}
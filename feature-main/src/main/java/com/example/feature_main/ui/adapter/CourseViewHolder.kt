package com.example.feature_main.ui.adapter

import androidx.recyclerview.widget.RecyclerView
import com.example.feature.main.R
import com.example.feature.main.databinding.ItemCourseBinding
import com.example.core_network.models.Course
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

internal class CourseViewHolder(
    private val binding: ItemCourseBinding,
    private val onItemClick: (Course) -> Unit,
    private val onFavoriteClick: (Course) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    var isFavorite = false

    fun bind(item: Course) {
        binding.apply {
            title.text = item.title
            description.text = item.text
            price.text = item.formattedPrice()
            rating.text = item.rate
            date.text = formatDate(item.publishDate)

            favoriteIcon.setImageResource(
                if (item.hasLike) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_outline
            )
            isFavorite = item.hasLike

            root.setOnClickListener { onItemClick(item) }
            favoriteIcon.setOnClickListener {
                isFavorite = !isFavorite
                favoriteIcon.setImageResource(
                    if (isFavorite) R.drawable.ic_favorite_filled
                    else R.drawable.ic_favorite_outline
                )
                onFavoriteClick(item)

            }
        }
    }

    private fun formatDate(inputDate: String): String {
        val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val outputFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))

        return try {
            val date = LocalDate.parse(inputDate, inputFormatter)
            date.format(outputFormatter)
        } catch (e: Exception) {
            inputDate
        }
    }
}
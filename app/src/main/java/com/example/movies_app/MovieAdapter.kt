package com.example.movies_app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movies_app.data.Movie
import com.example.movies_app.databinding.ItemMovieBinding

private object MovieDiff : DiffUtil.ItemCallback<Movie>() {
    override fun areItemsTheSame(oldItem: Movie, newItem: Movie) = oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: Movie, newItem: Movie) = oldItem == newItem
}

class MovieAdapter(
    private val onClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.ViewHolder>(MovieDiff) {

    // false = small cards in a horizontal row, true = 3-column grid ("See all")
    private var expanded = false

    fun setExpanded(value: Boolean) {
        if (expanded != value) {
            expanded = value
            notifyDataSetChanged()
        }
    }

    inner class ViewHolder(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private fun dp(value: Int) =
            (value * binding.root.resources.displayMetrics.density).toInt()

        fun bind(movie: Movie) {
            // Row mode: fixed 100dp card. Grid mode: card fills its column.
            val rootParams = binding.root.layoutParams as ViewGroup.MarginLayoutParams
            val cardParams = binding.posterCard.layoutParams
            if (expanded) {
                rootParams.width = ViewGroup.LayoutParams.MATCH_PARENT
                rootParams.marginStart = dp(6)
                rootParams.marginEnd = dp(6)
                rootParams.bottomMargin = dp(16)
                cardParams.width = ViewGroup.LayoutParams.MATCH_PARENT
            } else {
                rootParams.width = dp(100)
                rootParams.marginStart = 0
                rootParams.marginEnd = dp(12)
                rootParams.bottomMargin = 0
                cardParams.width = dp(100)
            }
            binding.root.layoutParams = rootParams
            binding.posterCard.layoutParams = cardParams

            binding.titleText.text = movie.title
            binding.ratingText.text =
                binding.root.context.getString(R.string.home_rating, movie.rating.toString())
            Glide.with(binding.root)
                .load(movie.image)
                .placeholder(R.color.surface)
                .error(R.color.border)
                .centerCrop()
                .into(binding.posterImage)
            binding.root.setOnClickListener { onClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))
}
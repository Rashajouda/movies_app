package com.example.movies_app

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.movies_app.data.Movie
import com.example.movies_app.data.MovieData
import com.example.movies_app.databinding.FragmentMovieDetailBinding

class MovieDetailFragment : Fragment() {

    private lateinit var binding: FragmentMovieDetailBinding
    private var isFavorite = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMovieDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val movieId = arguments?.getInt("movieId", 1) ?: 1
        val movie = MovieData.getMovieById(movieId) ?: MovieData.movies.first()

        bindMovie(movie)
        setupButtons(movie)
    }

    private fun bindMovie(movie: Movie) {
        Glide.with(this)
            .load(movie.image)
            .placeholder(R.color.featured_bg)
            .error(R.color.featured_bg)
            .centerCrop()
            .into(binding.moviePoster)

        binding.movieTitle.text = movie.title
        binding.movieYear.text = movie.year.toString()
        binding.movieDuration.text = movie.durationText
        binding.movieRating.text = getString(R.string.home_rating, movie.rating.toString())
        binding.movieDescription.text = movie.description

        // Genre chips
        val genres = MovieData.categoryNames(movie)
        val genreChips = listOf(binding.genreChip1, binding.genreChip2)
        genreChips.forEachIndexed { index, chip ->
            if (index < genres.size) {
                chip.text = genres[index]
                chip.isVisible = true
            } else {
                chip.isVisible = false
            }
        }

        // Cast list
        val actorNames = listOf(
            binding.actorName1,
            binding.actorName2,
            binding.actorName3,
            binding.actorName4
        )
        actorNames.forEachIndexed { index, nameView ->
            val actorItem = nameView.parent as View
            if (index < movie.cast.size) {
                nameView.text = movie.cast[index]
                actorItem.isVisible = true
            } else {
                actorItem.isVisible = false
            }
        }
    }

    private fun setupButtons(movie: Movie) {
        binding.backButton.setOnClickListener {
            if (!findNavController().popBackStack()) {
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }
        }

        binding.favoriteButton.setOnClickListener {
            isFavorite = !isFavorite
            val tintColor = if (isFavorite) R.color.primary else R.color.text_primary
            binding.favoriteButton.imageTintList =
                ColorStateList.valueOf(ContextCompat.getColor(requireContext(), tintColor))
            val message = if (isFavorite) {
                "Added ${movie.title} to favorites"
            } else {
                "Removed ${movie.title} from favorites"
            }
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }

        val playAction = View.OnClickListener {
            Toast.makeText(requireContext(), "Playing ${movie.title}", Toast.LENGTH_SHORT).show()
        }
        binding.playButton.setOnClickListener(playAction)
        binding.watchNowButton.setOnClickListener(playAction)
    }
}

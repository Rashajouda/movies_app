package com.example.movies_app

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movies_app.data.Movie
import com.example.movies_app.data.MovieData
import com.example.movies_app.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding

    private val popularAdapter = MovieAdapter { onMovieClick(it) }
    private val newReleasesAdapter = MovieAdapter { onMovieClick(it) }
    private var featuredMovie: Movie? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupFeatured()
        setupLists()
        setupSeeAll()
        setupSearch()
    }

    private fun setupFeatured() {
        featuredMovie = MovieData.featured().firstOrNull()
        val movie = featuredMovie
        binding.featuredCard.isVisible = movie != null
        if (movie == null) return

        binding.featuredTitle.text = movie.title
        val genre = MovieData.categoryNames(movie).firstOrNull()
        binding.featuredMeta.text = listOfNotNull(genre, movie.durationText).joinToString(" • ")
        Glide.with(this).load(movie.image).centerCrop().into(binding.featuredImage)
        binding.featuredCard.setOnClickListener { onMovieClick(movie) }
    }

    private fun setupLists() {
        binding.popularRecycler.adapter = popularAdapter
        binding.newReleasesRecycler.adapter = newReleasesAdapter
        popularAdapter.submitList(MovieData.popular())
        newReleasesAdapter.submitList(MovieData.newReleases())
        binding.popularRecycler.isNestedScrollingEnabled = false
        binding.newReleasesRecycler.isNestedScrollingEnabled = false
    }

    // "See all": turns the horizontal row into a 3-column grid (and back)
    private fun setupSeeAll() {
        bindSeeAll(binding.popularSeeAll, binding.popularRecycler, popularAdapter)
        bindSeeAll(binding.newReleasesSeeAll, binding.newReleasesRecycler, newReleasesAdapter)
    }

    private fun bindSeeAll(seeAll: TextView, recycler: RecyclerView, adapter: MovieAdapter) {
        var expanded = false
        seeAll.setOnClickListener {
            expanded = !expanded
            if (expanded) {
                recycler.layoutManager = GridLayoutManager(requireContext(), 3)
                recycler.setPadding(dp(14), recycler.paddingTop, dp(14), recycler.paddingBottom)
            } else {
                recycler.layoutManager =
                    LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                recycler.setPadding(dp(20), recycler.paddingTop, dp(20), recycler.paddingBottom)
            }
            adapter.setExpanded(expanded)
            recycler.requestLayout()
            seeAll.setText(if (expanded) R.string.home_show_less else R.string.home_see_all)
        }
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    private fun setupSearch() {
        binding.searchInput.doAfterTextChanged { text ->
            val query = text?.toString().orEmpty().trim()
            val searching = query.isNotEmpty()

            val results = if (searching) searchMovies(query) else MovieData.popular()
            popularAdapter.submitList(results)

            binding.noResultsText.isVisible = searching && results.isEmpty()
            // While searching, show only the results list
            binding.featuredCard.isVisible = !searching && featuredMovie != null
            binding.newReleasesGroup.isVisible = !searching
        }

        binding.searchInput.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                v.clearFocus()
                val imm = requireContext()
                    .getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(v.windowToken, 0)
                true
            } else {
                false
            }
        }
    }

    // Search by title, cast, or category name
    private fun searchMovies(query: String): List<Movie> =
        MovieData.movies.filter { movie ->
            movie.title.contains(query, ignoreCase = true) ||
                    movie.cast.any { it.contains(query, ignoreCase = true) } ||
                    MovieData.categoryNames(movie).any { it.contains(query, ignoreCase = true) }
        }

    private fun onMovieClick(movie: Movie) {
        val bundle = bundleOf("movieId" to movie.id)
        findNavController().navigate(R.id.action_home_to_movie_detail, bundle)
    }
}
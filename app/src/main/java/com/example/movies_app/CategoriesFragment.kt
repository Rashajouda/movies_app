package com.example.movies_app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.movies_app.databinding.FragmentCategoriesBinding

class CategoriesFragment : Fragment() {
    private lateinit var binding: FragmentCategoriesBinding


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        binding = FragmentCategoriesBinding.inflate(layoutInflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViews()
    }

    private fun initViews(){
        val categories = listOf(
            Category(
                "Action",
                R.color.action_category,
                R.drawable.action_category,
                "124"
            ),
            Category(
                "Comedy",
                R.color.comedy_category,
                R.drawable.comedy_category,
                "98"
            ),
            Category(
                "Drama",
                R.color.drama_category,
                R.drawable.drama_category,
                "143"
            ),
            Category(
                "Horror",
                R.color.horror_category,
                R.drawable.horror_movie_category,
                "61"
            ),
            Category(
                "Animation",
                R.color.animation_category,
                R.drawable.animation_category,
                "77"
            ),
            Category(
                "Sci-Fi",
                R.color.sci_fi_category,
                R.drawable.sci_fi_category,
                "55"
            ),
        )

        val adapter = CategoryAdapter(categories) { category ->
            findNavController().navigate(R.id.action_categories_to_home)
        }
        binding.recyclerView.adapter = adapter
    }

}
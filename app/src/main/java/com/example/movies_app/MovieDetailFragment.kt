package com.example.movies_app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.movies_app.databinding.FragmentMovieDetailBinding


class MovieDetailFragment : Fragment() {
   private lateinit var binding: FragmentMovieDetailBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        binding = FragmentMovieDetailBinding.inflate(layoutInflater, container, false)
        return binding.root
    }




}
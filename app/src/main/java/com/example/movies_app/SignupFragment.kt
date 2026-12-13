package com.example.movies_app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.movies_app.databinding.FragmentSignupBinding
import android.content.Context.MODE_PRIVATE

class SignupFragment : Fragment() {
    private lateinit var binding: FragmentSignupBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.backButton.setOnClickListener {
            if (!findNavController().popBackStack()) {
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }
        }

        binding.signinText.setOnClickListener {
            findNavController().navigate(R.id.action_signup_to_signin)
        }

        binding.signupButton.setOnClickListener {
            val sharedPreferences = requireActivity().getSharedPreferences("user_prefs", MODE_PRIVATE)
sharedPreferences.edit().putBoolean("is_logged_in", true).apply()
            findNavController().navigate(R.id.action_signup_to_home)
        }
    }
}

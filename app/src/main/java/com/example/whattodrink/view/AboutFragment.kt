package com.example.whattodrink.view

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.whattodrink.R
import com.example.whattodrink.adapter.DrinkAdapter
import com.example.whattodrink.databinding.FragmentAboutBinding
import com.example.whattodrink.databinding.FragmentAddBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import androidx.core.net.toUri


@AndroidEntryPoint
class AboutFragment @Inject constructor() : Fragment() {

    private var _binding: FragmentAboutBinding? = null
    private val binding get() = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentAboutBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.igButton.setOnClickListener {

            val intent = Intent(Intent.ACTION_VIEW,
                "https://instagram.com/".toUri())

            startActivity(intent)
        }

        binding.gitButton.setOnClickListener {

            val intent = Intent(Intent.ACTION_VIEW,
                "https://github.com/".toUri())

            startActivity(intent)
        }
    }
}
package com.example.whattodrink.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isNotEmpty
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.whattodrink.R
import com.example.whattodrink.adapter.DrinkAdapter
import com.example.whattodrink.databinding.FragmentAddBinding
import com.example.whattodrink.model.DrinkModel
import com.example.whattodrink.viewmodel.AddViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AddFragment  : Fragment() {

    private var _binding: FragmentAddBinding? = null
    private val binding get() = _binding!!

    lateinit var drinkAdapter: DrinkAdapter

    private val viewModel: AddViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentAddBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.addButton.setOnClickListener {

            //Edit Text
            val drinkText = binding.addText.text.toString()

            //Add Drink
            if (drinkText.isNotEmpty()) {
                val addedDrink = DrinkModel(drinkText)
                viewModel.addDrink(addedDrink)

                //After adding clear edittext
                binding.addText.text!!.clear()
            } else {
                Toast.makeText(requireContext(), "No add", Toast.LENGTH_SHORT).show()

            }

            //Updated message
            viewLifecycleOwner.lifecycleScope.launch {
                viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.uiState.collect { state ->
                        Toast.makeText(requireContext(),state?: "", Toast.LENGTH_SHORT).show()
                    }
                }
            }

        }



        //Deleting drink
        drinkAdapter = DrinkAdapter(
            emptyList()) //First an empty list
        {   drink -> //Callback lambda fun
            viewModel.deleteDrink(drink) //Delete operation
        }
        binding.addRecyclerView.adapter = drinkAdapter
        binding.addRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Collects drink updates safely within the lifecycle to update the UI.
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.drink.collect { add ->
                    drinkAdapter.updateList(add)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
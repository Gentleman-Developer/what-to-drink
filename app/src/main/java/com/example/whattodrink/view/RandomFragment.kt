package com.example.whattodrink.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.whattodrink.R
import com.example.whattodrink.databinding.FragmentRandomBinding
import com.example.whattodrink.model.DrinkModel
import com.example.whattodrink.viewmodel.RandomViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class RandomFragment : Fragment() {

    //ViewBinding
    private var _binding : FragmentRandomBinding? = null
    private val binding  get() = _binding!!

    private val viewModel: RandomViewModel by viewModels()
    private var currentList: List<DrinkModel> = emptyList()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        //ViewBinding
        _binding = FragmentRandomBinding.inflate(inflater, container, false)
        return  binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuHost : MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {

            //Inflate toolbar to the menu
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.tool_up_bar,menu)
            }

            //Manage toolbar clicks
            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when(menuItem.itemId) {

                    R.id.addBeverage -> {
                        //Go Add Fragment
                        findNavController().navigate(R.id.action_randomFragment_to_addFragment)
                        true
                    }
                    R.id.about -> {
                        //Go About Fragment
                        findNavController().navigate(R.id.action_randomFragment_to_aboutFragment)
                        true
                    }
                    else -> false
                }
            }
        },viewLifecycleOwner, Lifecycle.State.RESUMED)

                binding.randomButton.setOnClickListener {
                    viewModel.loadDrink()
                val  randomDrink = currentList.randomOrNull()
                    binding.randomText.text = randomDrink?.drinkName ?: "What to Drink"

                }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.drinkState.collect { drink ->
                    currentList = drink as List<DrinkModel>
                }


            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
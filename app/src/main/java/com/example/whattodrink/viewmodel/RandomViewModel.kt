package com.example.whattodrink.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.whattodrink.model.DrinkModel
import com.example.whattodrink.repository.DrinkRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RandomViewModel @Inject constructor(
    private val repository: DrinkRepository
) : ViewModel() {

    //Changeable value
    private val _drinkState = MutableStateFlow<List<DrinkModel?>>(listOf())

    //Only readable value
    val drinkState: StateFlow<List<DrinkModel?>> = _drinkState

    //Getting one drink from database
    fun loadDrink() {
        viewModelScope.launch {
            repository.getDrink().collect { drinkModel ->
                _drinkState.value = drinkModel
            }
        }
    }
}
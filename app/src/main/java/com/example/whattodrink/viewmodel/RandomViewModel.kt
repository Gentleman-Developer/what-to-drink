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

    private val _drinkState = MutableStateFlow<DrinkModel?>(null)
    val drinkState: StateFlow<DrinkModel?> = _drinkState

    fun loadDrink() {

        viewModelScope.launch {
            repository.getDrink().collect { drinkModel ->
                _drinkState.value = drinkModel
            }
        }
    }
}
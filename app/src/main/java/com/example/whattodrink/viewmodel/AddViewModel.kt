package com.example.whattodrink.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.whattodrink.model.DrinkModel
import com.example.whattodrink.repository.DrinkRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddViewModel @Inject constructor(
    private val repository: DrinkRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<String?>(null)
    val uiState : StateFlow<String?> = _uiState

    val drink: Flow<List<DrinkModel>> = repository.getDrink()



    //Adding drink to the database
    fun addDrink(drink: DrinkModel) {
        viewModelScope.launch {
            try {
                repository.insert(drink)
                _uiState.value = "Drink added successfully"
            } catch (e: Exception) {
                _uiState.value = "Error: ${e.message}"
            }
        }
    }

    //Deleting drink to the database
    fun deleteDrink(drink: DrinkModel) {
        viewModelScope.launch {
            try {
                repository.delete(drink)
                _uiState.value = "Drink deleted successfully"
            } catch (e: Exception) {
                _uiState.value = "Error: ${e.message}"
            }
        }
    }
}
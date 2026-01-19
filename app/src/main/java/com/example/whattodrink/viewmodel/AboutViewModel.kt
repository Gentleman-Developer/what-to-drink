package com.example.whattodrink.viewmodel

import androidx.lifecycle.ViewModel
import com.example.whattodrink.repository.DrinkRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AboutViewModel @Inject constructor(
    private val repository: DrinkRepository
): ViewModel() {


}
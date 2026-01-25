package com.example.whattodrink.repository

import com.example.whattodrink.model.DrinkModel
import kotlinx.coroutines.flow.Flow

interface DrinkRepoInterface {

    suspend fun insert(drink: DrinkModel)

    suspend fun delete(drink: DrinkModel)

    fun getDrink() : Flow<List<DrinkModel>>
}
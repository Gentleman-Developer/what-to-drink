package com.example.whattodrink.repository

import com.example.whattodrink.database.Drinkdao
import com.example.whattodrink.model.DrinkModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DrinkRepository @Inject constructor(
    private val drinkdao: Drinkdao ) : DrinkRepoInterface {

    override suspend fun insert(drink: DrinkModel) {
        drinkdao.insertDrink(drink)
    }

    override suspend fun delete(drink: DrinkModel) {
        drinkdao.deleteDrink(drink)
    }

    override fun getDrink(): Flow<List<DrinkModel>> {
        return drinkdao.getOneDrink()
    }


}
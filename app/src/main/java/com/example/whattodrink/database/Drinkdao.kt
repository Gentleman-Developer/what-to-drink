package com.example.whattodrink.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.whattodrink.model.DrinkModel
import kotlinx.coroutines.flow.Flow

@Dao
interface Drinkdao {

        //Get all Drinks from database
        @Query("SELECT * FROM drinks")
        fun getAll() : Flow<List<DrinkModel>>

        //Insert drink
        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insertDrink(drinkModel: DrinkModel)

        //Delete drink
        @Delete
        suspend fun deleteDrink(drinkModel: DrinkModel)
}
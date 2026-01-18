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

        //Get drink from database
        @Query("SELECT * FROM drinks ORDER BY RANDOM() LIMIT 1")
        fun getOneDrink() : Flow<DrinkModel>

        //Insert drink
        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insertDrink(drinkModel: DrinkModel)

        //Delete drink
        @Delete
        suspend fun deleteDrink(drinkModel: DrinkModel)
}
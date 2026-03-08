package com.example.whattodrink.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.whattodrink.model.DrinkModel


@Database(entities = [DrinkModel::class], version = 1)
abstract class Drinkdb : RoomDatabase() {
    abstract fun drinkDao(): Drinkdao


}
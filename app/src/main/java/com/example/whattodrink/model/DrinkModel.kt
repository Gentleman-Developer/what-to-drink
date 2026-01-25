package com.example.whattodrink.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "drinks")
class DrinkModel(
    //Column name
    @ColumnInfo("drinkName")
    var drinkName: String

) {
    //id will be autoGenerate
    @PrimaryKey(autoGenerate = true)
    var id: Int? = null
}
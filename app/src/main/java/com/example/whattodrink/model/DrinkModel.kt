package com.example.whattodrink.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "drinks")
class DrinkModel(

    //id will be autoGenerate
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    //Column name
    @ColumnInfo("drinkName")
    var drinkName: String

)
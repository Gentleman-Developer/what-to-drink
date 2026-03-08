package com.example.whattodrink.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "drinks")
data class DrinkModel(
    @ColumnInfo(name = "drinkName") // name parametresini eklemek daha güvenlidir
    var drinkName: String
) {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0 // 0 verince Room otomatik artırır
}
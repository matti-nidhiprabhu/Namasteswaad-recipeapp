package com.example.namasteswaad

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipe")
data class Recipe(
    @PrimaryKey(autoGenerate = true) var uid: Int = 0, // Primary key should be at the top
    var img: String,
    var tittle: String,
    var des: String,
    var ing: String,
    var category: String
)


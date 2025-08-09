package com.example.namasteswaad
import androidx.room.Dao
import androidx.room.Query
import com.example.namasteswaad.Recipe

@Dao
interface Dao {
    @Query("SELECT * FROM recipe")
    fun getAll():List<Recipe> // Use List<Recipe> for non-nullable list
}

package com.example.namasteswaad

import androidx.room.Dao
import androidx.room.Query
import com.example.namasteswaad.Recipe

@Dao
interface RecipeDao { // Rename to avoid conflict with the keyword 'Dao'
    @Query("SELECT * FROM recipe")
    fun getAll(): List<Recipe>
}

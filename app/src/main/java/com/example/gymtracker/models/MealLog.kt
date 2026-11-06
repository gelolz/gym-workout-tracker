package com.example.gymtracker.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class MealLog(
    @PrimaryKey(autoGenerate = true)
    val id: String = "",
    val mealName: String,
    val calories: Int,
    val proteinGrams: Int,
    val date: String
)

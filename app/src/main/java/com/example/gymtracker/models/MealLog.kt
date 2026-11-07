package com.example.gymtracker.models

data class MealLog(
    val id: String = "",
    val mealName: String,
    val calories: Int,
    val proteinGrams: Int,
    val date: String
)

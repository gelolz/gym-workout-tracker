package com.example.gymtracker.models

data class WorkoutRoutine(
    val id: Int,
    val title: String,
    val targetMuscle: String,
    val difficulty: String,
    val iconRes: Int
)

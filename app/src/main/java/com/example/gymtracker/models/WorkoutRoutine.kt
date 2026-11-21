package com.example.gymtracker.models

data class WorkoutRoutine(
    val id: String = "",
    val title: String,
    val targetMuscle: String,
    val difficulty: String
)

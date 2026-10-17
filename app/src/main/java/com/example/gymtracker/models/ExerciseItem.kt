package com.example.gymtracker.models

data class ExerciseItem(
    val id: Int,
    val name: String,
    val muscleGroup: String,
    val defaultSets: Int,
    val defaultReps: Int,
    val iconRes: Int
)

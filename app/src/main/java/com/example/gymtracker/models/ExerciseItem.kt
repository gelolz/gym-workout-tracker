package com.example.gymtracker.models

data class ExerciseItem(
    val id: String = "",
    val name: String,
    val muscleGroup: String,
    val defaultSets: Int,
    val defaultReps: Int
)

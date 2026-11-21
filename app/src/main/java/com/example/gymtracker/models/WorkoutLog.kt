package com.example.gymtracker.models

data class WorkoutLog(
    val id: String = "",
    val routineId: String,
    val date: String,
    val durationMinutes: Int,
    val notes: String
)

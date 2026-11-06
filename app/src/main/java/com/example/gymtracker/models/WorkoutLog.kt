package com.example.gymtracker.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WorkoutLog(
    @PrimaryKey(autoGenerate = true)
    val id: String = "",
    val routineId: String,    // points to WorkoutRoutine
    val date: String,
    val durationMinutes: Int,
    val notes: String
)

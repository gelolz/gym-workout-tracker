package com.example.gymtracker.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WorkoutRoutine(
    @PrimaryKey(autoGenerate = true)
    val id: String = "",
    val title: String,
    val targetMuscle: String,
    val difficulty: String
)

package com.example.gymtracker.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ExerciseItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val muscleGroup: String,
    val defaultSets: Int,
    val defaultReps: Int,
    val iconRes: Int
)

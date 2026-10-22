package com.example.gymtracker.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FitnessGoal(
    @PrimaryKey(autoGenerate = true)
    val id: String = "",
    val goalName: String,
    val targetDate: String,
    val priority: String,
    val isCompleted: Boolean
)

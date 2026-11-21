package com.example.gymtracker.models

data class FitnessGoal(
    val id: String = "",
    val goalName: String,
    val targetDate: String,
    val priority: String,
    val isCompleted: Boolean
)

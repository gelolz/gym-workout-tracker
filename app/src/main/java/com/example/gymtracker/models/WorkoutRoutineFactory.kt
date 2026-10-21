package com.example.gymtracker.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class WorkoutRoutineFactory(
    private val routineRepository: WorkoutRoutineRepository,
    private val goalRepository: FitnessGoalRepository,
    private val exerciseRepository: ExerciseItemRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WorkoutViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WorkoutViewModel(routineRepository, goalRepository, exerciseRepository) as T
        }
        throw IllegalArgumentException("Unknown View Model")
    }
}

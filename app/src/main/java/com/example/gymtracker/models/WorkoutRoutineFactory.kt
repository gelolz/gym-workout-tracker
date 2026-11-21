package com.example.gymtracker.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.gymtracker.repository.AuthRepository
import com.example.gymtracker.repository.ExerciseItemRepository
import com.example.gymtracker.repository.FitnessGoalRepository
import com.example.gymtracker.repository.MealLogRepository
import com.example.gymtracker.repository.WorkoutLogRepository
import com.example.gymtracker.repository.WorkoutRoutineRepository
import com.example.gymtracker.viewmodel.AuthViewModel
import com.example.gymtracker.viewmodel.WorkoutViewModel

class WorkoutRoutineFactory(
    private val routineRepository: WorkoutRoutineRepository,
    private val goalRepository: FitnessGoalRepository,
    private val exerciseRepository: ExerciseItemRepository,
    private val workoutLogRepository: WorkoutLogRepository = WorkoutLogRepository(),
    private val mealLogRepository: MealLogRepository = MealLogRepository(),
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom
                (WorkoutViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WorkoutViewModel(
                routineRepository,
                goalRepository,
                exerciseRepository,
                workoutLogRepository,
                mealLogRepository,
            ) as T
        }
        if(modelClass.isAssignableFrom(
            AuthViewModel:: class.java
        )) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(authRepository) as T
        }
        throw IllegalArgumentException("Unknown View Model")
    }
}

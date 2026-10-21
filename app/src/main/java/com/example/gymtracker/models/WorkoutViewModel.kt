package com.example.gymtracker.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class WorkoutViewModel(
    private val workoutRepository: WorkoutRoutineRepository,
    private val goalRepository: FitnessGoalRepository,
    private val exerciseRepository: ExerciseItemRepository
) : ViewModel() {

    val routineList: Flow<List<WorkoutRoutine>> = workoutRepository.routine
    val goalList: Flow<List<FitnessGoal>> = goalRepository.goal
    val exerciseList: Flow<List<ExerciseItem>> = exerciseRepository.exercise

    // Routine CRUD
    fun deleteRoutine(id: Int) {
        viewModelScope.launch {
            val routine = routineList.first().find { it.id == id }
            routine?.let {
                workoutRepository.deleteRoutine(it)
            }
        }
    }

    fun addRoutine(
        title: String,
        targetMuscle: String,
        difficulty: String
    ) {
        viewModelScope.launch {
            workoutRepository.addRoutine(
                WorkoutRoutine(
                    title = title,
                    targetMuscle = targetMuscle,
                    difficulty = difficulty
                )
            )
        }
    }

    fun updateRoutine(
        id: Int,
        title: String,
        targetMuscle: String,
        difficulty: String
    ) {
        viewModelScope.launch {
            val routine = routineList.first().find { it.id == id }
            routine?.let {
                workoutRepository.updateRoutine(
                    routine = it.copy(
                        title = title,
                        targetMuscle = targetMuscle,
                        difficulty = difficulty
                    )
                )
            }
        }
    }

    // Exercise CRUD
    fun deleteExercise(id: Int) {
        viewModelScope.launch {
            val exercise = exerciseList.first().find { it.id == id }
            exercise?.let {
                exerciseRepository.deleteExercise(it)
            }
        }
    }

    fun addExercise(
        name: String,
        muscleGroup: String,
        sets: Int,
        reps: Int
    ) {
        viewModelScope.launch {
            exerciseRepository.addExercise(
                ExerciseItem(
                    name = name,
                    muscleGroup = muscleGroup,
                    defaultSets = sets,
                    defaultReps = reps,
                    iconRes = 0
                )
            )
        }
    }

    fun updateExercise(
        id: Int,
        name: String,
        muscleGroup: String,
        sets: Int,
        reps: Int
    ) {
        viewModelScope.launch {
            val exercise = exerciseList.first().find { it.id == id }
            exercise?.let {
                exerciseRepository.updateExercise(
                    exercise = it.copy(
                        name = name,
                        muscleGroup = muscleGroup,
                        defaultSets = sets,
                        defaultReps = reps
                    )
                )
            }
        }
    }

    // Goal CRUD
    fun deleteGoal(id: Int) {
        viewModelScope.launch {
            val goal = goalList.first().find { it.id == id }
            goal?.let {
                goalRepository.deleteGoal(it)
            }
        }
    }

    fun addGoal(
        goalName: String,
        targetDate: String,
        priority: String
    ) {
        viewModelScope.launch {
            goalRepository.addGoal(
                FitnessGoal(
                    goalName = goalName,
                    targetDate = targetDate,
                    priority = priority,
                    isCompleted = false
                )
            )
        }
    }

    fun updateGoal(
        id: Int,
        goalName: String,
        targetDate: String,
        priority: String,
        isCompleted: Boolean
    ) {
        viewModelScope.launch {
            val goal = goalList.first().find { it.id == id }
            goal?.let {
                goalRepository.updateGoal(
                    goal = it.copy(
                        goalName = goalName,
                        targetDate = targetDate,
                        priority = priority,
                        isCompleted = isCompleted
                    )
                )
            }
        }
    }
}

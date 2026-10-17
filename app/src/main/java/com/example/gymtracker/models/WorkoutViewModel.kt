package com.example.gymtracker.models

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gymtracker.R

class WorkoutViewModel : ViewModel() {

    var routineList by mutableStateOf(
        listOf(
            WorkoutRoutine(1, "Chest & Triceps Hypertrophy", "Chest, Triceps", "Intermediate", R.drawable.ic_launcher_foreground),
            WorkoutRoutine(2, "Leg Day Power", "Quads, Hamstrings, Calves", "Advanced", R.drawable.ic_launcher_foreground)
        )
    )
        private set

    var exerciseList by mutableStateOf(
        listOf(
            ExerciseItem(1, "Bench Press", "Chest", 4, 10, R.drawable.ic_launcher_foreground),
            ExerciseItem(2, "Squat", "Legs", 4, 8, R.drawable.ic_launcher_foreground),
            ExerciseItem(3, "Deadlift", "Back", 3, 5, R.drawable.ic_launcher_foreground)
        )
    )
        private set

    var goalList by mutableStateOf(
        listOf(
            FitnessGoal(1, "Bench Press 100kg", "2026-12-31", "High", false),
            FitnessGoal(2, "Run 5k under 22 mins", "2026-06-30", "Medium", true)
        )
    )
        private set

    // Routine CRUD
    fun deleteRoutine(id: Int) {
        routineList = routineList.filter { it.id != id }
    }

    fun addRoutine(title: String, targetMuscle: String, difficulty: String) {
        val newRoutine = WorkoutRoutine(
            id = (routineList.maxOfOrNull { it.id } ?: 0) + 1,
            title = title,
            targetMuscle = targetMuscle,
            difficulty = difficulty,
            iconRes = R.drawable.ic_launcher_foreground
        )
        routineList = routineList + newRoutine
    }

    fun getRoutineById(id: Int): WorkoutRoutine? {
        return routineList.find { it.id == id }
    }

    fun updateRoutine(id: Int, title: String, targetMuscle: String, difficulty: String) {
        routineList = routineList.map {
            if (it.id == id) it.copy(title = title, targetMuscle = targetMuscle, difficulty = difficulty) else it
        }
    }

    // Exercise CRUD
    fun deleteExercise(id: Int) {
        exerciseList = exerciseList.filter { it.id != id }
    }

    fun addExercise(name: String, muscleGroup: String, sets: Int, reps: Int) {
        val newExercise = ExerciseItem(
            id = (exerciseList.maxOfOrNull { it.id } ?: 0) + 1,
            name = name,
            muscleGroup = muscleGroup,
            defaultSets = sets,
            defaultReps = reps,
            iconRes = R.drawable.ic_launcher_foreground
        )
        exerciseList = exerciseList + newExercise
    }

    fun getExerciseById(id: Int): ExerciseItem? {
        return exerciseList.find { it.id == id }
    }

    fun updateExercise(id: Int, name: String, muscleGroup: String, sets: Int, reps: Int) {
        exerciseList = exerciseList.map {
            if (it.id == id) it.copy(name = name, muscleGroup = muscleGroup, defaultSets = sets, defaultReps = reps) else it
        }
    }

    // Goal CRUD
    fun deleteGoal(id: Int) {
        goalList = goalList.filter { it.id != id }
    }

    fun addGoal(goalName: String, targetDate: String, priority: String) {
        val newGoal = FitnessGoal(
            id = (goalList.maxOfOrNull { it.id } ?: 0) + 1,
            goalName = goalName,
            targetDate = targetDate,
            priority = priority,
            isCompleted = false
        )
        goalList = goalList + newGoal
    }

    fun getGoalById(id: Int): FitnessGoal? {
        return goalList.find { it.id == id }
    }

    fun updateGoal(id: Int, goalName: String, targetDate: String, priority: String, isCompleted: Boolean) {
        goalList = goalList.map {
            if (it.id == id) it.copy(goalName = goalName, targetDate = targetDate, priority = priority, isCompleted = isCompleted) else it
        }
    }
}

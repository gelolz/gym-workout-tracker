package com.example.gymtracker.models

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class WorkoutViewModel(
    private val workoutRepository: WorkoutRoutineRepository,
    private val goalRepository: FitnessGoalRepository,
    private val exerciseRepository: ExerciseItemRepository
) : ViewModel() {

    private val _routines = mutableStateOf<List<WorkoutRoutine>>(emptyList())
    val routine: State<List<WorkoutRoutine>> = _routines

    init {
        getRoutine()
    }

    private val _exercise = mutableStateOf<List<ExerciseItem>>(emptyList())
    val exercise: State<List<ExerciseItem>> = _exercise

    init {
        getExercise()
    }

    private val _goal = mutableStateOf<List<FitnessGoal>>(emptyList())
    val goal: State<List<FitnessGoal>> = _goal

    init {
        getGoal()
    }

    // Routine CRUD
    fun deleteRoutine(id: String) {
        workoutRepository.deleteRoutine(id)
    }

    fun addRoutine(
        title: String,
        targetMuscle: String,
        difficulty: String
    ) {
        val routineModel = WorkoutRoutine(
            title = title,
            targetMuscle = targetMuscle,
            difficulty = difficulty
        )
        workoutRepository.addRoutine(routineModel)
    }

    fun updateRoutine(
        id: String,
        title: String,
        targetMuscle: String,
        difficulty: String
    ) {
        workoutRepository.updateRoutine(id, title, targetMuscle, difficulty)
    }

    fun getRoutine() {
        workoutRepository.getRoutine { result ->
            _routines.value = result
        }
    }

    // Exercise CRUD
    fun deleteExercise(id: String) {
        exerciseRepository.deleteExercise(id)
    }

    fun addExercise(
        name: String,
        muscleGroup: String,
        sets: Int,
        reps: Int
    ) {
        val exerciseModel = ExerciseItem(
            name = name,
            muscleGroup = muscleGroup,
            defaultSets = sets,
            defaultReps = reps
        )
        exerciseRepository.addExercise(exerciseModel)
    }

    fun updateExercise(
        id: String,
        name: String,
        muscleGroup: String,
        sets: Int,
        reps: Int
    ) {
        exerciseRepository.updateExercise(id, name, muscleGroup, sets, reps)
    }

    fun getExercise() {
        exerciseRepository.getExercise { result ->
            _exercise.value = result
        }
    }

    // Goal CRUD
    fun deleteGoal(id: String) {
        goalRepository.deleteGoal(id)
    }

    fun addGoal(
        goalName: String,
        targetDate: String,
        priority: String,
        isCompleted: Boolean
    ) {
        val goalModel = FitnessGoal(
            goalName = goalName,
            targetDate = targetDate,
            priority = priority,
            isCompleted = isCompleted
        )
        goalRepository.addGoal(goalModel)
    }

    fun updateGoal(
        id: String,
        goalName: String,
        targetDate: String,
        priority: String,
        isCompleted: Boolean
    ) {
        goalRepository.updateGoal(id, goalName, targetDate, priority, isCompleted)
    }

    fun getGoal() {
        goalRepository.getGoal { result ->
            _goal.value = result
        }
    }
}

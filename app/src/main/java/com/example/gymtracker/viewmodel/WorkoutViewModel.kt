package com.example.gymtracker.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.gymtracker.models.ExerciseItem
import com.example.gymtracker.models.FitnessGoal
import com.example.gymtracker.models.MealLog
import com.example.gymtracker.models.WorkoutLog
import com.example.gymtracker.models.WorkoutRoutine
import com.example.gymtracker.repository.ExerciseItemRepository
import com.example.gymtracker.repository.FitnessGoalRepository
import com.example.gymtracker.repository.MealLogRepository
import com.example.gymtracker.repository.WorkoutLogRepository
import com.example.gymtracker.repository.WorkoutRoutineRepository

class WorkoutViewModel(
    private val workoutRepository: WorkoutRoutineRepository,
    private val goalRepository: FitnessGoalRepository,
    private val exerciseRepository: ExerciseItemRepository,
    private val workoutLogRepository: WorkoutLogRepository = WorkoutLogRepository(),
    private val mealLogRepository: MealLogRepository = MealLogRepository()
) : ViewModel() {

    private val _routines = mutableStateOf<List<WorkoutRoutine>>(emptyList())
    val routine: State<List<WorkoutRoutine>> = _routines

    private val _exercise = mutableStateOf<List<ExerciseItem>>(emptyList())
    val exercise: State<List<ExerciseItem>> = _exercise

    private val _goal = mutableStateOf<List<FitnessGoal>>(emptyList())
    val goal: State<List<FitnessGoal>> = _goal

    private val _workoutLogs = mutableStateOf<List<WorkoutLog>>(emptyList())
    val workoutLogs: State<List<WorkoutLog>> = _workoutLogs

    private val _mealLogs = mutableStateOf<List<MealLog>>(emptyList())
    val mealLogs: State<List<MealLog>> = _mealLogs

    init {
        getRoutine()
        getExercise()
        getGoal()
        getWorkoutLog()
        getMealLog()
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

    fun updateRoutine(routine: WorkoutRoutine) {
        workoutRepository.updateRoutine(routine)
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

    fun updateExercise(exercise: ExerciseItem) {
        exerciseRepository.updateExercise(exercise)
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

    fun updateGoal(goal: FitnessGoal) {
        goalRepository.updateGoal(goal)
    }

    fun getGoal() {
        goalRepository.getGoal { result ->
            _goal.value = result
        }
    }

    // WorkoutLog CRUD
    fun deleteWorkoutLog(id: String) {
        workoutLogRepository.deleteWorkoutLog(id)
    }

    fun addWorkoutLog(
        routineId: String,
        date: String,
        durationMinutes: Int,
        notes: String
    ) {
        val log = WorkoutLog(
            routineId = routineId,
            date = date,
            durationMinutes = durationMinutes,
            notes = notes
        )
        workoutLogRepository.addWorkoutLog(log)
    }

    fun updateWorkoutLog(log: WorkoutLog) {
        workoutLogRepository.updateWorkoutLog(log)
    }

    fun getWorkoutLog() {
        workoutLogRepository.getWorkoutLog { result ->
            _workoutLogs.value = result
        }
    }

    // MealLog CRUD
    fun deleteMealLog(id: String) {
        mealLogRepository.deleteMealLog(id)
    }

    fun addMealLog(
        mealName: String,
        calories: Int,
        proteinGrams: Int,
        date: String
    ) {
        val log = MealLog(
            mealName = mealName,
            calories = calories,
            proteinGrams = proteinGrams,
            date = date
        )
        mealLogRepository.addMealLog(log)
    }

    fun updateMealLog(log: MealLog) {
        mealLogRepository.updateMealLog(log)
    }

    fun getMealLog() {
        mealLogRepository.getMealLog { result ->
            _mealLogs.value = result
        }
    }
}
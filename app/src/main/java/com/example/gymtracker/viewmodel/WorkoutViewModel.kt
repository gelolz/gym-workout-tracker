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

    private var isListenersInitialized = false

    init {
        refreshAll()
    }

    fun refreshAll() {
        if (!isListenersInitialized) {
            isListenersInitialized = true
            getRoutine()
            getExercise()
            getGoal()
            getWorkoutLog()
            getMealLog()
        }
    }

    // Routine CRUD
    fun deleteRoutine(id: String) {
        _routines.value = _routines.value.filter { it.id != id }
        workoutRepository.deleteRoutine(id)
    }

    fun addRoutine(
        title: String,
        targetMuscle: String,
        difficulty: String
    ) {
        val tempId = System.currentTimeMillis().toString()
        val routineModel = WorkoutRoutine(
            id = tempId,
            title = title,
            targetMuscle = targetMuscle,
            difficulty = difficulty
        )
        _routines.value = _routines.value + routineModel
        workoutRepository.addRoutine(routineModel)
    }

    fun updateRoutine(routine: WorkoutRoutine) {
        _routines.value = _routines.value.map { if (it.id == routine.id) routine else it }
        workoutRepository.updateRoutine(routine)
    }

    fun getRoutine() {
        workoutRepository.getRoutine { result ->
            if (result.isNotEmpty()) {
                _routines.value = result
            }
        }
    }

    // Exercise CRUD
    fun deleteExercise(id: String) {
        _exercise.value = _exercise.value.filter { it.id != id }
        exerciseRepository.deleteExercise(id)
    }

    fun addExercise(
        name: String,
        muscleGroup: String,
        sets: Int,
        reps: Int
    ) {
        val tempId = System.currentTimeMillis().toString()
        val exerciseModel = ExerciseItem(
            id = tempId,
            name = name,
            muscleGroup = muscleGroup,
            defaultSets = sets,
            defaultReps = reps
        )
        _exercise.value = _exercise.value + exerciseModel
        exerciseRepository.addExercise(exerciseModel)
    }

    fun updateExercise(exercise: ExerciseItem) {
        _exercise.value = _exercise.value.map { if (it.id == exercise.id) exercise else it }
        exerciseRepository.updateExercise(exercise)
    }

    fun getExercise() {
        exerciseRepository.getExercise { result ->
            if (result.isNotEmpty()) {
                _exercise.value = result
            }
        }
    }

    // Goal CRUD
    fun deleteGoal(id: String) {
        _goal.value = _goal.value.filter { it.id != id }
        goalRepository.deleteGoal(id)
    }

    fun addGoal(
        goalName: String,
        targetDate: String,
        priority: String,
        isCompleted: Boolean
    ) {
        val tempId = System.currentTimeMillis().toString()
        val goalModel = FitnessGoal(
            id = tempId,
            goalName = goalName,
            targetDate = targetDate,
            priority = priority,
            isCompleted = isCompleted
        )
        _goal.value = _goal.value + goalModel
        goalRepository.addGoal(goalModel)
    }

    fun updateGoal(goal: FitnessGoal) {
        _goal.value = _goal.value.map { if (it.id == goal.id) goal else it }
        goalRepository.updateGoal(goal)
    }

    fun getGoal() {
        goalRepository.getGoal { result ->
            if (result.isNotEmpty()) {
                _goal.value = result
            }
        }
    }

    // WorkoutLog CRUD
    fun deleteWorkoutLog(id: String) {
        _workoutLogs.value = _workoutLogs.value.filter { it.id != id }
        workoutLogRepository.deleteWorkoutLog(id)
    }

    fun addWorkoutLog(
        routineId: String,
        date: String,
        durationMinutes: Int,
        notes: String
    ) {
        val tempId = System.currentTimeMillis().toString()
        val log = WorkoutLog(
            id = tempId,
            routineId = routineId,
            date = date,
            durationMinutes = durationMinutes,
            notes = notes
        )
        _workoutLogs.value = _workoutLogs.value + log
        workoutLogRepository.addWorkoutLog(log)
    }

    fun updateWorkoutLog(log: WorkoutLog) {
        _workoutLogs.value = _workoutLogs.value.map { if (it.id == log.id) log else it }
        workoutLogRepository.updateWorkoutLog(log)
    }

    fun getWorkoutLog() {
        workoutLogRepository.getWorkoutLog { result ->
            if (result.isNotEmpty()) {
                _workoutLogs.value = result
            }
        }
    }

    // MealLog CRUD
    fun deleteMealLog(id: String) {
        _mealLogs.value = _mealLogs.value.filter { it.id != id }
        mealLogRepository.deleteMealLog(id)
    }

    fun addMealLog(
        mealName: String,
        calories: Int,
        proteinGrams: Int,
        date: String
    ) {
        val tempId = System.currentTimeMillis().toString()
        val log = MealLog(
            id = tempId,
            mealName = mealName,
            calories = calories,
            proteinGrams = proteinGrams,
            date = date
        )
        _mealLogs.value = _mealLogs.value + log
        mealLogRepository.addMealLog(log)
    }

    fun updateMealLog(log: MealLog) {
        _mealLogs.value = _mealLogs.value.map { if (it.id == log.id) log else it }
        mealLogRepository.updateMealLog(log)
    }

    fun getMealLog() {
        mealLogRepository.getMealLog { result ->
            if (result.isNotEmpty()) {
                _mealLogs.value = result
            }
        }
    }
}

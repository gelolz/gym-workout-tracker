package com.example.gymtracker.models

import kotlinx.coroutines.flow.Flow

class WorkoutRoutineRepository(
    private val routineDao: WorkoutRoutineDao
) {
    val routine: Flow<List<WorkoutRoutine>> = routineDao.getAllWorkoutRoutines()

    suspend fun addRoutine(routine: WorkoutRoutine) {
        routineDao.insert(routine)
    }

    suspend fun updateRoutine(routine: WorkoutRoutine) {
        routineDao.update(routine)
    }

    suspend fun deleteRoutine(routine: WorkoutRoutine) {
        routineDao.delete(routine)
    }
}

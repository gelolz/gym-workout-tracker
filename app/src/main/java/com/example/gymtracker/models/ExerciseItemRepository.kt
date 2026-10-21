package com.example.gymtracker.models

import kotlinx.coroutines.flow.Flow

class ExerciseItemRepository(
    private val exerciseDao: ExerciseItemDao
) {
    val exercise: Flow<List<ExerciseItem>> = exerciseDao.getAllExerciseItems()

    suspend fun addExercise(exercise: ExerciseItem) {
        exerciseDao.insert(exercise)
    }

    suspend fun updateExercise(exercise: ExerciseItem) {
        exerciseDao.update(exercise)
    }

    suspend fun deleteExercise(exercise: ExerciseItem) {
        exerciseDao.delete(exercise)
    }
}

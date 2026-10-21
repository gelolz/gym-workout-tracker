package com.example.gymtracker.models

import kotlinx.coroutines.flow.Flow

class FitnessGoalRepository(
    private val goalDao: FitnessGoalDao
) {
    val goal: Flow<List<FitnessGoal>> = goalDao.getAllFitnessGoals()

    suspend fun addGoal(goal: FitnessGoal) {
        goalDao.insert(goal)
    }

    suspend fun updateGoal(goal: FitnessGoal) {
        goalDao.update(goal)
    }

    suspend fun deleteGoal(goal: FitnessGoal) {
        goalDao.delete(goal)
    }
}

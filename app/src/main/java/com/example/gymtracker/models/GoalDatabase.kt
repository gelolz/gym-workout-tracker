package com.example.gymtracker.models

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [FitnessGoal::class],
    version = 1,
    exportSchema = false
)
abstract class GoalDatabase : RoomDatabase() {
    abstract fun goaldao(): FitnessGoalDao
}

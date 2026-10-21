package com.example.gymtracker.models

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FitnessGoalDao {

    @Query("SELECT * FROM FitnessGoal")
    fun getAllFitnessGoals(): Flow<List<FitnessGoal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(goal: FitnessGoal)

    @Update
    suspend fun update(goal: FitnessGoal)

    @Delete
    suspend fun delete(goal: FitnessGoal)
}

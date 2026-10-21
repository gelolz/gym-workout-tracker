package com.example.gymtracker.models

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutRoutineDao {

    @Query("SELECT * FROM WorkoutRoutine")
    fun getAllWorkoutRoutines(): Flow<List<WorkoutRoutine>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(routine: WorkoutRoutine)

    @Update
    suspend fun update(routine: WorkoutRoutine)

    @Delete
    suspend fun delete(routine: WorkoutRoutine)
}

package com.example.gymtracker.models

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseItemDao {

    @Query("SELECT * FROM ExerciseItem")
    fun getAllExerciseItems(): Flow<List<ExerciseItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(exerciseItem: ExerciseItem)

    @Update
    suspend fun update(exerciseItem: ExerciseItem)

    @Delete
    suspend fun delete(exerciseItem: ExerciseItem)
}

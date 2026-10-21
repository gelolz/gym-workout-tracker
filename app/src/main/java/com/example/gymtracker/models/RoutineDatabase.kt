package com.example.gymtracker.models

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [WorkoutRoutine::class],
    version = 1,
    exportSchema = false
)
abstract class RoutineDatabase : RoomDatabase() {
    abstract fun routinedao(): WorkoutRoutineDao
}

package com.example.gymtracker.models

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ExerciseItem::class],
    version = 1,
    exportSchema = false
)
abstract class ExerciseDatabase : RoomDatabase() {
    abstract fun exercisedao(): ExerciseItemDao
}

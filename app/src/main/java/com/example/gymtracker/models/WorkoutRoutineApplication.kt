package com.example.gymtracker.models

import android.app.Application
import androidx.room.Room

class WorkoutRoutineApplication : Application() {

    val routineDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            RoutineDatabase::class.java,
            "routine_database"
        ).build()
    }

    val goalDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            GoalDatabase::class.java,
            "goal_database"
        ).build()
    }

    val exerciseDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            ExerciseDatabase::class.java,
            "exercise_database"
        ).build()
    }

    val workoutRoutineRepository by lazy {
        WorkoutRoutineRepository(routineDao = routineDatabase.routinedao())
    }

    val fitnessGoalRepository by lazy {
        FitnessGoalRepository(goalDao = goalDatabase.goaldao())
    }

    val exerciseItemRepository by lazy {
        ExerciseItemRepository(exerciseDao = exerciseDatabase.exercisedao())
    }
}

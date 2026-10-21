package com.example.gymtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gymtracker.models.WorkoutRoutineApplication
import com.example.gymtracker.navigation.AppNavigation
import com.example.gymtracker.ui.theme.GymWorkoutTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val app = application as WorkoutRoutineApplication
            GymWorkoutTrackerTheme {
                AppNavigation(
                    routineRepository = app.workoutRoutineRepository,
                    goalRepository = app.fitnessGoalRepository,
                    exerciseRepository = app.exerciseItemRepository
                )
            }
        }
    }
}

package com.example.gymtracker.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gymtracker.models.ExerciseItemRepository
import com.example.gymtracker.models.FitnessGoalRepository
import com.example.gymtracker.models.WorkoutRoutineFactory
import com.example.gymtracker.models.WorkoutRoutineRepository
import com.example.gymtracker.models.WorkoutViewModel
import com.example.gymtracker.screens.*

@Composable
fun AppNavigation(
    routineRepository: WorkoutRoutineRepository,
    goalRepository: FitnessGoalRepository,
    exerciseRepository: ExerciseItemRepository
) {
    val navController = rememberNavController()
    val viewModel: WorkoutViewModel = viewModel(
        factory = WorkoutRoutineFactory(routineRepository, goalRepository, exerciseRepository)
    )

    NavHost(
        navController = navController,
        startDestination = "dashboard"
    ) {
        composable("dashboard") {
            DashboardScreen(navController)
        }
        // Routines
        composable("routinelist") {
            RoutineListScreen(navController, viewModel)
        }
        composable("addroutine") {
            AddRoutineScreen(navController, viewModel)
        }
        composable("updateroutine/{routineid}") { entry ->
            val id = entry.arguments?.getString("routineid")?.toIntOrNull() ?: -1
            UpdateRoutineScreen(id, navController, viewModel)
        }
        // Exercises
        composable("exerciselist") {
            ExerciseLibraryScreen(navController, viewModel)
        }
        composable("addexercise") {
            AddExerciseScreen(navController, viewModel)
        }
        composable("updateexercise/{exerciseid}") { entry ->
            val id = entry.arguments?.getString("exerciseid")?.toIntOrNull() ?: -1
            UpdateExerciseScreen(id, navController, viewModel)
        }
        // Goals
        composable("goallist") {
            GoalListScreen(navController, viewModel)
        }
        composable("addgoal") {
            AddGoalScreen(navController, viewModel)
        }
        composable("updategoal/{goalid}") { entry ->
            val id = entry.arguments?.getString("goalid")?.toIntOrNull() ?: -1
            UpdateGoalScreen(id, navController, viewModel)
        }
    }
}

package com.example.gymtracker.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gymtracker.models.WorkoutRoutineFactory
import com.example.gymtracker.repository.*
import com.example.gymtracker.screens.*
import com.example.gymtracker.viewmodel.AuthViewModel
import com.example.gymtracker.viewmodel.WorkoutViewModel

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : BottomNavItem("dashboard", "Dashboard", Icons.Default.Dashboard)
    object Routines : BottomNavItem("routinelist", "Routines", Icons.Default.FitnessCenter)
    object Exercises : BottomNavItem("exerciselist", "Exercises", Icons.AutoMirrored.Filled.FormatListBulleted)
    object Goals : BottomNavItem("goallist", "Goals", Icons.Default.EmojiEvents)
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val routineRepository = WorkoutRoutineRepository()
    val exerciseRepository = ExerciseItemRepository()
    val goalRepository = FitnessGoalRepository()
    val workoutLogRepository = WorkoutLogRepository()
    val mealLogRepository = MealLogRepository()
    val authRepository = AuthRepository()

    val authViewModel: AuthViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return AuthViewModel(authRepository) as T
            }
        }
    )

    val viewModel: WorkoutViewModel = viewModel(
        factory = WorkoutRoutineFactory(
            routineRepository,
            goalRepository,
            exerciseRepository,
            workoutLogRepository,
            mealLogRepository
        )
    )

    val bottomNavItems = listOf(
        BottomNavItem.Dashboard,
        BottomNavItem.Routines,
        BottomNavItem.Exercises,
        BottomNavItem.Goals
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isTopLevelDestination = bottomNavItems.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (isTopLevelDestination) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.title) },
                            label = { Text(item.title) }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(paddingValues)
        ) {
            // Auth Routes
            composable("splash") {
                SplashScreen(navController, authViewModel)
            }
            composable("login") {
                LoginScreen(navController, authViewModel)
            }
            composable("registration") {
                RegistrationScreen(navController, authViewModel)
            }

            // Dashboard
            composable("dashboard") {
                DashboardScreen(navController, viewModel, authViewModel)
            }

            // Routines
            composable("routinelist") {
                RoutineListScreen(navController, viewModel)
            }
            composable("addroutine") {
                AddRoutineScreen(navController, viewModel)
            }
            composable("updateroutine/{routineid}") { entry ->
                val id = entry.arguments?.getString("routineid") ?: ""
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
                val id = entry.arguments?.getString("exerciseid") ?: ""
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
                val id = entry.arguments?.getString("goalid") ?: ""
                UpdateGoalScreen(id, navController, viewModel)
            }

            // Workout Logs
            composable("workoutloglist") {
                WorkoutLogListScreen(navController, viewModel)
            }
            composable("addworkoutlog") {
                AddWorkoutLogScreen(navController, viewModel)
            }
            composable("updateworkoutlog/{logid}") { entry ->
                val id = entry.arguments?.getString("logid") ?: ""
                UpdateWorkoutLogScreen(id, navController, viewModel)
            }

            // Meal Logs
            composable("mealloglist") {
                MealLogListScreen(navController, viewModel)
            }
            composable("addmeallog") {
                AddMealLogScreen(navController, viewModel)
            }
            composable("updatemeallog/{mealid}") { entry ->
                val id = entry.arguments?.getString("mealid") ?: ""
                UpdateMealLogScreen(id, navController, viewModel)
            }
        }
    }
}

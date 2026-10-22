package com.example.gymtracker.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymtracker.models.WorkoutRoutine
import com.example.gymtracker.models.WorkoutViewModel

@Composable
fun UpdateRoutineScreen(
    routineId: String,
    navController: NavController,
    workoutModel: WorkoutViewModel
) {
    val context = LocalContext.current
    val routineList = workoutModel.routine.value
    val routine = routineList.find { it.id == routineId }

    var title by remember(routine) { mutableStateOf(routine?.title ?: "") }
    var targetMuscle by remember(routine) { mutableStateOf(routine?.targetMuscle ?: "") }
    var difficulty by remember(routine) { mutableStateOf(routine?.difficulty ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Update Workout Routine",
                    style = MaterialTheme.typography.titleLarge
                )

                TextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Routine Title") },
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = targetMuscle,
                    onValueChange = { targetMuscle = it },
                    label = { Text("Target Muscles") },
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = difficulty,
                    onValueChange = { difficulty = it },
                    label = { Text("Difficulty") },
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (title.isNotBlank() && targetMuscle.isNotBlank() && difficulty.isNotBlank()) {
                            val updatedRoutine = WorkoutRoutine(
                                id = routineId,
                                title = title,
                                targetMuscle = targetMuscle,
                                difficulty = difficulty
                            )
                            workoutModel.updateRoutine(updatedRoutine)
                            Toast.makeText(context, "Routine updated successfully!", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        } else {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Text(text = "UPDATE ROUTINE")
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        navController.popBackStack()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text(text = "BACK")
                }
            }
        }
    }
}

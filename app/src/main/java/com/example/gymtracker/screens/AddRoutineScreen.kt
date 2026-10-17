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
import com.example.gymtracker.models.WorkoutViewModel

@Composable
fun AddRoutineScreen(
    navController: NavController,
    workoutModel: WorkoutViewModel
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    var targetMuscle by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf("") }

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
                    text = "Add New Workout Routine",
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
                    label = { Text("Target Muscles (e.g. Chest, Triceps)") },
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = difficulty,
                    onValueChange = { difficulty = it },
                    label = { Text("Difficulty (Beginner/Intermediate/Advanced)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (title.isNotBlank() && targetMuscle.isNotBlank() && difficulty.isNotBlank()) {
                            workoutModel.addRoutine(title, targetMuscle, difficulty)
                            Toast.makeText(context, "Routine added successfully!", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        } else {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Text(text = "SAVE ROUTINE")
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

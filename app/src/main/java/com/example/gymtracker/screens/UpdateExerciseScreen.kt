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
fun UpdateExerciseScreen(
    exerciseId: Int,
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    val exerciseList by viewModel.exerciseList.collectAsState(initial = emptyList())
    val exercise = exerciseList.find { it.id == exerciseId }

    var name by remember { mutableStateOf("") }
    var muscleGroup by remember { mutableStateOf("") }
    var setsStr by remember { mutableStateOf("") }
    var repsStr by remember { mutableStateOf("") }

    LaunchedEffect(exercise) {
        exercise?.let {
            name = it.name
            muscleGroup = it.muscleGroup
            setsStr = it.defaultSets.toString()
            repsStr = it.defaultReps.toString()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Update Exercise", style = MaterialTheme.typography.titleLarge)

                TextField(value = name, onValueChange = { name = it }, label = { Text("Exercise Name") }, modifier = Modifier.fillMaxWidth())
                TextField(value = muscleGroup, onValueChange = { muscleGroup = it }, label = { Text("Muscle Group") }, modifier = Modifier.fillMaxWidth())
                TextField(value = setsStr, onValueChange = { setsStr = it }, label = { Text("Default Sets") }, modifier = Modifier.fillMaxWidth())
                TextField(value = repsStr, onValueChange = { repsStr = it }, label = { Text("Default Reps") }, modifier = Modifier.fillMaxWidth())

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val sets = setsStr.toIntOrNull()
                        val reps = repsStr.toIntOrNull()
                        if (name.isNotBlank() && muscleGroup.isNotBlank() && sets != null && reps != null) {
                            viewModel.updateExercise(exerciseId, name, muscleGroup, sets, reps)
                            Toast.makeText(context, "Exercise updated!", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        } else {
                            Toast.makeText(context, "Please enter valid details", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Text("UPDATE EXERCISE")
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text("BACK")
                }
            }
        }
    }
}

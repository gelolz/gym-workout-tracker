package com.example.gymtracker.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymtracker.models.ExerciseItem
import com.example.gymtracker.viewmodel.WorkoutViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateExerciseScreen(
    exerciseId: String,
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    val exerciseList = viewModel.exercise.value
    val exercise = exerciseList.find { it.id == exerciseId }

    var name by remember(exercise) { mutableStateOf(exercise?.name ?: "") }
    var muscleGroup by remember(exercise) { mutableStateOf(exercise?.muscleGroup ?: "") }
    var setsStr by remember(exercise) { mutableStateOf(exercise?.defaultSets?.toString() ?: "3") }
    var repsStr by remember(exercise) { mutableStateOf(exercise?.defaultReps?.toString() ?: "10") }

    val popularMuscleGroups = listOf("Chest", "Back", "Legs", "Arms", "Shoulders", "Abs")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Exercise", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Edit Exercise Details",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Exercise Name") },
                        leadingIcon = { Icon(Icons.Default.FitnessCenter, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = muscleGroup,
                        onValueChange = { muscleGroup = it },
                        label = { Text("Muscle Group") },
                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.FormatListBulleted, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    Text(
                        text = "Quick Muscle Suggestions",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        popularMuscleGroups.take(4).forEach { muscle ->
                            FilterChip(
                                selected = muscleGroup.equals(muscle, ignoreCase = true),
                                onClick = { muscleGroup = muscle },
                                label = { Text(muscle) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = setsStr,
                            onValueChange = { setsStr = it },
                            label = { Text("Default Sets") },
                            leadingIcon = { Icon(Icons.Default.Repeat, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = repsStr,
                            onValueChange = { repsStr = it },
                            label = { Text("Default Reps") },
                            leadingIcon = { Icon(Icons.Default.Repeat, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                        onClick = {
                            val sets = setsStr.toIntOrNull()
                            val reps = repsStr.toIntOrNull()
                            if (name.isNotBlank() && muscleGroup.isNotBlank() && sets != null && reps != null) {
                                val updatedExercise = ExerciseItem(
                                    id = exerciseId,
                                    name = name,
                                    muscleGroup = muscleGroup,
                                    defaultSets = sets,
                                    defaultReps = reps
                                )
                                viewModel.updateExercise(updatedExercise)
                                Toast.makeText(context, "Exercise updated successfully!", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            } else {
                                Toast.makeText(context, "Please enter valid details", Toast.LENGTH_SHORT).show()
                            }
                        }
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "UPDATE EXERCISE", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

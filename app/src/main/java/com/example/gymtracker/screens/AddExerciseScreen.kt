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
import com.example.gymtracker.viewmodel.WorkoutViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExerciseScreen(
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var muscleGroup by remember { mutableStateOf("") }
    var setsStr by remember { mutableStateOf("3") }
    var repsStr by remember { mutableStateOf("10") }

    var nameError by remember { mutableStateOf<String?>(null) }
    var muscleError by remember { mutableStateOf<String?>(null) }
    var setsError by remember { mutableStateOf<String?>(null) }
    var repsError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        var isValid = true
        if (name.isBlank()) {
            nameError = "Exercise name cannot be empty"
            isValid = false
        } else {
            nameError = null
        }

        if (muscleGroup.isBlank()) {
            muscleError = "Muscle group cannot be empty"
            isValid = false
        } else {
            muscleError = null
        }

        val setsVal = setsStr.toIntOrNull()
        if (setsVal == null || setsVal <= 0) {
            setsError = "Must be > 0"
            isValid = false
        } else {
            setsError = null
        }

        val repsVal = repsStr.toIntOrNull()
        if (repsVal == null || repsVal <= 0) {
            repsError = "Must be > 0"
            isValid = false
        } else {
            repsError = null
        }

        return isValid
    }

    val popularMuscleGroups = listOf("Chest", "Back", "Legs", "Arms", "Shoulders", "Abs")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Exercise", fontWeight = FontWeight.Bold) },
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
                        text = "Exercise Configuration",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            if (it.isNotBlank()) nameError = null
                        },
                        label = { Text("Exercise Name") },
                        placeholder = { Text("e.g. Barbell Bench Press") },
                        leadingIcon = { Icon(Icons.Default.FitnessCenter, contentDescription = null) },
                        isError = nameError != null,
                        supportingText = nameError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = muscleGroup,
                        onValueChange = {
                            muscleGroup = it
                            if (it.isNotBlank()) muscleError = null
                        },
                        label = { Text("Muscle Group") },
                        placeholder = { Text("e.g. Chest") },
                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.FormatListBulleted, contentDescription = null) },
                        isError = muscleError != null,
                        supportingText = muscleError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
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
                                onClick = {
                                    muscleGroup = muscle
                                    muscleError = null
                                },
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
                            onValueChange = {
                                setsStr = it
                                if (it.toIntOrNull() != null && it.toInt() > 0) setsError = null
                            },
                            label = { Text("Default Sets") },
                            leadingIcon = { Icon(Icons.Default.Repeat, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = setsError != null,
                            supportingText = setsError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = repsStr,
                            onValueChange = {
                                repsStr = it
                                if (it.toIntOrNull() != null && it.toInt() > 0) repsError = null
                            },
                            label = { Text("Default Reps") },
                            leadingIcon = { Icon(Icons.Default.Repeat, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = repsError != null,
                            supportingText = repsError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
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
                            if (validate()) {
                                viewModel.addExercise(name, muscleGroup, setsStr.toInt(), repsStr.toInt())
                                Toast.makeText(context, "Exercise added successfully!", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            }
                        }
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "SAVE EXERCISE", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

package com.example.gymtracker.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymtracker.models.WorkoutLog
import com.example.gymtracker.viewmodel.WorkoutViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateWorkoutLogScreen(
    logId: String,
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    val logList = viewModel.workoutLogs.value
    val routines = viewModel.routine.value
    val log = logList.find { it.id == logId }

    var selectedRoutineId by remember(log) { mutableStateOf(log?.routineId ?: routines.firstOrNull()?.id ?: "") }
    var date by remember(log) { mutableStateOf(log?.date ?: "") }
    var durationMinutesStr by remember(log) { mutableStateOf(log?.durationMinutes?.toString() ?: "45") }
    var notes by remember(log) { mutableStateOf(log?.notes ?: "") }

    // Validation State
    var dateError by remember { mutableStateOf<String?>(null) }
    var durationError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        var isValid = true
        if (date.isBlank()) {
            dateError = "Date cannot be empty"
            isValid = false
        } else {
            dateError = null
        }

        val durationVal = durationMinutesStr.toIntOrNull()
        if (durationVal == null || durationVal <= 0) {
            durationError = "Duration must be a positive number (> 0)"
            isValid = false
        } else {
            durationError = null
        }

        return isValid
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Workout Log", fontWeight = FontWeight.Bold) },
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
                        text = "Edit Workout Log",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    if (routines.isNotEmpty()) {
                        Text(
                            text = "Select Routine",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            routines.take(3).forEach { routine ->
                                FilterChip(
                                    selected = selectedRoutineId == routine.id,
                                    onClick = { selectedRoutineId = routine.id },
                                    label = { Text(routine.title) },
                                    leadingIcon = { Icon(Icons.Default.FitnessCenter, contentDescription = null, modifier = Modifier.size(16.dp)) }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = date,
                        onValueChange = {
                            date = it
                            if (it.isNotBlank()) dateError = null
                        },
                        label = { Text("Date (YYYY-MM-DD)") },
                        leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                        isError = dateError != null,
                        supportingText = dateError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = durationMinutesStr,
                        onValueChange = {
                            durationMinutesStr = it
                            if (it.toIntOrNull() != null && it.toInt() > 0) durationError = null
                        },
                        label = { Text("Duration (Minutes)") },
                        leadingIcon = { Icon(Icons.Default.Timer, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = durationError != null,
                        supportingText = durationError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Notes & Comments") },
                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.Notes, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        minLines = 2
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        onClick = {
                            if (validate()) {
                                val updatedLog = WorkoutLog(
                                    id = logId,
                                    routineId = selectedRoutineId,
                                    date = date,
                                    durationMinutes = durationMinutesStr.toInt(),
                                    notes = notes
                                )
                                viewModel.updateWorkoutLog(updatedLog)
                                Toast.makeText(context, "Workout log updated!", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            }
                        }
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "UPDATE WORKOUT LOG", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

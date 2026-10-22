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
import kotlinx.coroutines.NonCancellable.isCompleted

@Composable
fun AddGoalScreen(
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    var goalName by remember { mutableStateOf("") }
    var targetDate by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("") }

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
                Text("Add Fitness Goal", style = MaterialTheme.typography.titleLarge)

                TextField(value = goalName, onValueChange = { goalName = it }, label = { Text("Goal Name") }, modifier = Modifier.fillMaxWidth())
                TextField(value = targetDate, onValueChange = { targetDate = it }, label = { Text("Target Date (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
                TextField(value = priority, onValueChange = { priority = it }, label = { Text("Priority (Low/Medium/High)") }, modifier = Modifier.fillMaxWidth())

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (goalName.isNotBlank() && targetDate.isNotBlank() && priority.isNotBlank()) {
                            viewModel.addGoal(goalName, targetDate, priority, isCompleted )
                            Toast.makeText(context, "Goal added!", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        } else {
                            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Text("SAVE GOAL")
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

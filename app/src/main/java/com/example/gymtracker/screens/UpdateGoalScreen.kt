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
import com.example.gymtracker.models.FitnessGoal
import com.example.gymtracker.models.WorkoutViewModel

@Composable
fun UpdateGoalScreen(
    goalId: String,
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    val goalList = viewModel.goal.value
    val goal = goalList.find { it.id == goalId }

    var goalName by remember(goal) { mutableStateOf(goal?.goalName ?: "") }
    var targetDate by remember(goal) { mutableStateOf(goal?.targetDate ?: "") }
    var priority by remember(goal) { mutableStateOf(goal?.priority ?: "") }
    var isCompleted by remember(goal) { mutableStateOf(goal?.isCompleted ?: false) }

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
                Text("Update Fitness Goal", style = MaterialTheme.typography.titleLarge)

                TextField(value = goalName, onValueChange = { goalName = it }, label = { Text("Goal Name") }, modifier = Modifier.fillMaxWidth())
                TextField(value = targetDate, onValueChange = { targetDate = it }, label = { Text("Target Date") }, modifier = Modifier.fillMaxWidth())
                TextField(value = priority, onValueChange = { priority = it }, label = { Text("Priority") }, modifier = Modifier.fillMaxWidth())

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Completed?")
                    Checkbox(checked = isCompleted, onCheckedChange = { isCompleted = it })
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (goalName.isNotBlank() && targetDate.isNotBlank() && priority.isNotBlank()) {
                            val updatedGoal = FitnessGoal(
                                id = goalId,
                                goalName = goalName,
                                targetDate = targetDate,
                                priority = priority,
                                isCompleted = isCompleted
                            )
                            viewModel.updateGoal(updatedGoal)
                            Toast.makeText(context, "Goal updated!", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        } else {
                            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Text("UPDATE GOAL")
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

package com.example.gymtracker.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymtracker.models.MealLog
import com.example.gymtracker.viewmodel.WorkoutViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateMealLogScreen(
    mealId: String,
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val context = LocalContext.current
    val meals = viewModel.mealLogs.value
    val meal = meals.find { it.id == mealId }

    var mealName by remember(meal) { mutableStateOf(meal?.mealName ?: "") }
    var caloriesStr by remember(meal) { mutableStateOf(meal?.calories?.toString() ?: "") }
    var proteinGramsStr by remember(meal) { mutableStateOf(meal?.proteinGrams?.toString() ?: "") }
    var date by remember(meal) { mutableStateOf(meal?.date ?: "") }

    // Validation State
    var nameError by remember { mutableStateOf<String?>(null) }
    var caloriesError by remember { mutableStateOf<String?>(null) }
    var proteinError by remember { mutableStateOf<String?>(null) }
    var dateError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        var isValid = true
        if (mealName.isBlank()) {
            nameError = "Meal name cannot be empty"
            isValid = false
        } else {
            nameError = null
        }

        val calVal = caloriesStr.toIntOrNull()
        if (calVal == null || calVal < 0) {
            caloriesError = "Enter valid calories (e.g. 500)"
            isValid = false
        } else {
            caloriesError = null
        }

        val proVal = proteinGramsStr.toIntOrNull()
        if (proVal == null || proVal < 0) {
            proteinError = "Enter valid protein in grams (e.g. 35)"
            isValid = false
        } else {
            proteinError = null
        }

        if (date.isBlank()) {
            dateError = "Date cannot be empty"
            isValid = false
        } else {
            dateError = null
        }

        return isValid
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Meal Log", fontWeight = FontWeight.Bold) },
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
                        text = "Edit Meal Log",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = mealName,
                        onValueChange = {
                            mealName = it
                            if (it.isNotBlank()) nameError = null
                        },
                        label = { Text("Meal Name") },
                        leadingIcon = { Icon(Icons.Default.Restaurant, contentDescription = null) },
                        isError = nameError != null,
                        supportingText = nameError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = caloriesStr,
                            onValueChange = {
                                caloriesStr = it
                                if (it.toIntOrNull() != null && it.toInt() >= 0) caloriesError = null
                            },
                            label = { Text("Calories (kcal)") },
                            leadingIcon = { Icon(Icons.Default.LocalFireDepartment, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = caloriesError != null,
                            supportingText = caloriesError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = proteinGramsStr,
                            onValueChange = {
                                proteinGramsStr = it
                                if (it.toIntOrNull() != null && it.toInt() >= 0) proteinError = null
                            },
                            label = { Text("Protein (g)") },
                            leadingIcon = { Icon(Icons.Default.FitnessCenter, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = proteinError != null,
                            supportingText = proteinError?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )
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

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                        onClick = {
                            if (validate()) {
                                val updatedMeal = MealLog(
                                    id = mealId,
                                    mealName = mealName,
                                    calories = caloriesStr.toInt(),
                                    proteinGrams = proteinGramsStr.toInt(),
                                    date = date
                                )
                                viewModel.updateMealLog(updatedMeal)
                                Toast.makeText(context, "Meal log updated!", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            }
                        }
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "UPDATE MEAL LOG", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

package com.example.gymtracker.repository

import android.util.Log
import com.example.gymtracker.models.MealLog
import com.google.firebase.firestore.FirebaseFirestore

class MealLogRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addMealLog(mealLog: MealLog) {
        val log = hashMapOf(
            "mealName" to mealLog.mealName,
            "calories" to mealLog.calories,
            "proteinGrams" to mealLog.proteinGrams,
            "date" to mealLog.date
        )
        db.collection("coll_MealLogs")
            .add(log)
            .addOnSuccessListener {
                Log.d("MealLogRepo", "Meal Log Added Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("MealLogRepo", "Error encountered while saving meal log", e)
            }
    }

    fun getMealLog(onResult: (List<MealLog>) -> Unit) {
        db.collection("coll_MealLogs")
            .addSnapshotListener { snapshots, exception ->
                if (exception != null) {
                    Log.e("MealLogRepo", "Error fetching meal logs: $exception")
                    onResult(emptyList())
                }
                if (snapshots != null) {
                    val logs = snapshots.documents.map { document ->
                        val calVal = (document.get("calories") as? Number)?.toInt()
                            ?: document.getString("calories")?.toIntOrNull() ?: 0
                        val proteinVal = (document.get("proteinGrams") as? Number)?.toInt()
                            ?: document.getString("proteinGrams")?.toIntOrNull() ?: 0

                        MealLog(
                            id = document.id,
                            mealName = document.getString("mealName") ?: "",
                            calories = calVal,
                            proteinGrams = proteinVal,
                            date = document.getString("date") ?: ""
                        )
                    }
                    onResult(logs)
                }
            }
    }

    fun updateMealLog(mealLog: MealLog) {
        val logMap = mapOf(
            "mealName" to mealLog.mealName,
            "calories" to mealLog.calories,
            "proteinGrams" to mealLog.proteinGrams,
            "date" to mealLog.date
        )
        db.collection("coll_MealLogs").document(mealLog.id)
            .set(logMap)
            .addOnSuccessListener {
                Log.d("MealLogRepo", "Meal Log Updated Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("MealLogRepo", "Error updating meal log", e)
            }
    }

    fun deleteMealLog(id: String) {
        db.collection("coll_MealLogs").document(id)
            .delete()
            .addOnSuccessListener {
                Log.d("MealLogRepo", "Meal Log Deleted Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("MealLogRepo", "Error deleting meal log", e)
            }
    }
}

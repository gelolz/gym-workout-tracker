package com.example.gymtracker.repository

import android.util.Log
import com.example.gymtracker.models.FitnessGoal
import com.google.firebase.firestore.FirebaseFirestore

class FitnessGoalRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addGoal(fitnessGoal: FitnessGoal) {
        val goal = hashMapOf(
            "goalName" to fitnessGoal.goalName,
            "isCompleted" to fitnessGoal.isCompleted,
            "priority" to fitnessGoal.priority,
            "targetDate" to fitnessGoal.targetDate
        )
        db.collection("coll_FitnessGoal")
            .add(goal)
            .addOnSuccessListener {
                Log.d("GoalRepo", "Goal Added Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("GoalRepo", "Error encountered while saving", e)
            }
    }

    fun getGoal(onResult: (List<FitnessGoal>) -> Unit) {
        db.collection("coll_FitnessGoal")
            .addSnapshotListener { snapshots, exception ->
                if (exception != null) {
                    Log.e("GoalRepo", "Error fetching goals: $exception")
                    onResult(emptyList())
                }
                if (snapshots != null) {
                    val goal = snapshots.documents.map { document ->
                        FitnessGoal(
                            id = document.id,
                            goalName = document.getString("goalName") ?: "",
                            priority = document.getString("priority") ?: "",
                            targetDate = document.getString("targetDate") ?: "",
                            isCompleted = document.getBoolean("isCompleted") ?: false
                        )
                    }
                    onResult(goal)
                }
            }
    }

    fun updateGoal(fitnessGoal: FitnessGoal) {
        val goalMap = mapOf(
            "goalName" to fitnessGoal.goalName,
            "isCompleted" to fitnessGoal.isCompleted,
            "priority" to fitnessGoal.priority,
            "targetDate" to fitnessGoal.targetDate
        )
        db.collection("coll_FitnessGoal").document(fitnessGoal.id)
            .set(goalMap)
            .addOnSuccessListener {
                Log.d("GoalRepo", "Goal Updated Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("GoalRepo", "Error updating goal", e)
            }
    }

    fun deleteGoal(id: String) {
        db.collection("coll_FitnessGoal").document(id)
            .delete()
            .addOnSuccessListener {
                Log.d("GoalRepo", "Goal Deleted Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("GoalRepo", "Error deleting goal", e)
            }
    }
}

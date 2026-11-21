package com.example.gymtracker.repository

import android.util.Log
import com.example.gymtracker.models.WorkoutRoutine
import com.google.firebase.firestore.FirebaseFirestore

class WorkoutRoutineRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addRoutine(workoutRoutine: WorkoutRoutine) {
        val routine = hashMapOf(
            "Difficulty" to workoutRoutine.difficulty,
            "Routine Title" to workoutRoutine.title,
            "Target Muscles" to workoutRoutine.targetMuscle
        )
        db.collection("coll_WorkoutRoutines")
            .add(routine)
            .addOnSuccessListener {
                Log.d("RoutineRepo", "Routine Added Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("RoutineRepo", "Error encountered while saving", e)
            }
    }

    fun getRoutine(onResult: (List<WorkoutRoutine>) -> Unit) {
        db.collection("coll_WorkoutRoutines")
            .addSnapshotListener { snapshots, exception ->
                if (exception != null) {
                    Log.e("RoutineRepo", "Error fetching routines: $exception")
                    onResult(emptyList())
                }
                if (snapshots != null) {
                    val routine = snapshots.documents.map { document ->
                        WorkoutRoutine(
                            id = document.id,
                            difficulty = document.getString("Difficulty") ?: "",
                            title = document.getString("Routine Title") ?: "",
                            targetMuscle = document.getString("Target Muscles") ?: ""
                        )
                    }
                    onResult(routine)
                }
            }
    }

    fun updateRoutine(workoutRoutine: WorkoutRoutine) {
        val routineMap = mapOf(
            "Difficulty" to workoutRoutine.difficulty,
            "Routine Title" to workoutRoutine.title,
            "Target Muscles" to workoutRoutine.targetMuscle
        )
        db.collection("coll_WorkoutRoutines").document(workoutRoutine.id)
            .set(routineMap)
            .addOnSuccessListener {
                Log.d("RoutineRepo", "Routine Updated Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("RoutineRepo", "Error updating routine", e)
            }
    }

    fun deleteRoutine(id: String) {
        db.collection("coll_WorkoutRoutines").document(id)
            .delete()
            .addOnSuccessListener {
                Log.d("RoutineRepo", "Routine Deleted Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("RoutineRepo", "Error deleting routine", e)
            }
    }
}

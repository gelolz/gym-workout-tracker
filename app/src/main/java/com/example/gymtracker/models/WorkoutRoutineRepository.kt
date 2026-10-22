package com.example.gymtracker.models

import android.util.Log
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

    fun updateRoutine(id: String, title: String, targetMuscle: String, difficulty: String) {
        val routine = hashMapOf(
            "Difficulty" to difficulty,
            "Routine Title" to title,
            "Target Muscles" to targetMuscle
        )
        db.collection("coll_WorkoutRoutines").document(id)
            .set(routine)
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

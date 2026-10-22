package com.example.gymtracker.models

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore

class ExerciseItemRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addExercise(exerciseItem: ExerciseItem) {
        val exercise = hashMapOf(
            "defaultReps" to exerciseItem.defaultReps,
            "defaultSets" to exerciseItem.defaultSets,
            "muscleGroup" to exerciseItem.muscleGroup,
            "name" to exerciseItem.name
        )
        db.collection("coll_ExerciseItems")
            .add(exercise)
            .addOnSuccessListener {
                Log.d("ExerciseRepo", "Exercise Added Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("ExerciseRepo", "Error encountered while saving", e)
            }
    }

    fun getExercise(onResult: (List<ExerciseItem>) -> Unit) {
        db.collection("coll_ExerciseItems")
            .addSnapshotListener { snapshots, exception ->
                if (exception != null) {
                    Log.e("ExerciseRepo", "Error fetching exercises: $exception")
                    onResult(emptyList())
                }
                if (snapshots != null) {
                    val exercise = snapshots.documents.map { document ->
                        val setsVal = (document.get("defaultSets") as? Long)?.toInt()
                            ?: document.getString("defaultSets")?.toIntOrNull() ?: 0
                        val repsVal = (document.get("defaultReps") as? Long)?.toInt()
                            ?: document.getString("defaultReps")?.toIntOrNull() ?: 0

                        ExerciseItem(
                            id = document.id,
                            defaultReps = repsVal,
                            defaultSets = setsVal,
                            muscleGroup = document.getString("muscleGroup") ?: "",
                            name = document.getString("name") ?: ""
                        )
                    }
                    onResult(exercise)
                }
            }
    }

    fun updateExercise(id: String, name: String, muscleGroup: String, sets: Int, reps: Int) {
        val exercise = hashMapOf(
            "defaultReps" to reps,
            "defaultSets" to sets,
            "muscleGroup" to muscleGroup,
            "name" to name
        )
        db.collection("coll_ExerciseItems").document(id)
            .set(exercise)
            .addOnSuccessListener {
                Log.d("ExerciseRepo", "Exercise Updated Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("ExerciseRepo", "Error updating exercise", e)
            }
    }

    fun deleteExercise(id: String) {
        db.collection("coll_ExerciseItems").document(id)
            .delete()
            .addOnSuccessListener {
                Log.d("ExerciseRepo", "Exercise Deleted Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("ExerciseRepo", "Error deleting exercise", e)
            }
    }
}

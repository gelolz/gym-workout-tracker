package com.example.gymtracker.repository

import android.util.Log
import com.example.gymtracker.models.WorkoutLog
import com.google.firebase.firestore.FirebaseFirestore

class WorkoutLogRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addWorkoutLog(workoutLog: WorkoutLog) {
        val log = hashMapOf(
            "routineId" to workoutLog.routineId,
            "date" to workoutLog.date,
            "durationMinutes" to workoutLog.durationMinutes,
            "notes" to workoutLog.notes
        )
        db.collection("coll_WorkoutLogs")
            .add(log)
            .addOnSuccessListener {
                Log.d("WorkoutLogRepo", "Workout Log Added Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("WorkoutLogRepo", "Error encountered while saving workout log", e)
            }
    }

    fun getWorkoutLog(onResult: (List<WorkoutLog>) -> Unit) {
        db.collection("coll_WorkoutLogs")
            .addSnapshotListener { snapshots, exception ->
                if (exception != null) {
                    Log.e("WorkoutLogRepo", "Error fetching workout logs: $exception")
                    onResult(emptyList())
                }
                if (snapshots != null) {
                    val logs = snapshots.documents.map { document ->
                        val durationVal = (document.get("durationMinutes") as? Number)?.toInt()
                            ?: document.getString("durationMinutes")?.toIntOrNull() ?: 0

                        WorkoutLog(
                            id = document.id,
                            routineId = document.getString("routineId") ?: "",
                            date = document.getString("date") ?: "",
                            durationMinutes = durationVal,
                            notes = document.getString("notes") ?: ""
                        )
                    }
                    onResult(logs)
                }
            }
    }

    fun updateWorkoutLog(workoutLog: WorkoutLog) {
        val logMap = mapOf(
            "routineId" to workoutLog.routineId,
            "date" to workoutLog.date,
            "durationMinutes" to workoutLog.durationMinutes,
            "notes" to workoutLog.notes
        )
        db.collection("coll_WorkoutLogs").document(workoutLog.id)
            .set(logMap)
            .addOnSuccessListener {
                Log.d("WorkoutLogRepo", "Workout Log Updated Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("WorkoutLogRepo", "Error updating workout log", e)
            }
    }

    fun deleteWorkoutLog(id: String) {
        db.collection("coll_WorkoutLogs").document(id)
            .delete()
            .addOnSuccessListener {
                Log.d("WorkoutLogRepo", "Workout Log Deleted Successfully")
            }
            .addOnFailureListener { e ->
                Log.e("WorkoutLogRepo", "Error deleting workout log", e)
            }
    }
}

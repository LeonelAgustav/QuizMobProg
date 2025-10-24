package com.example.quizmobprog.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.ktx.snapshots
import com.google.firebase.firestore.ktx.toObjects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class TaskRepository {

    // Mendapatkan instance Firestore
    private val db = FirebaseFirestore.getInstance()

    // Menentukan koleksi (database "tabel") di Firestore
    private val taskCollection = db.collection("tasks")

    fun getAllTasks(): Flow<List<Task>> {
        return taskCollection
            .orderBy("timestamp", Query.Direction.DESCENDING) // Tampilkan yg terbaru di atas
            .snapshots() // Membuat listener real-time
            .map { snapshot ->
                snapshot.toObjects<Task>() // Konversi data Firestore ke List<Task>
            }
    }

    suspend fun addTask(taskName: String, customDate: String = "") {
        try {
            val task = Task(
                name = taskName,
                timestamp = com.google.firebase.Timestamp.now(), // Waktu saat ini
                completed = false,
                customDate = customDate
            )
            taskCollection.add(task).await() // await() menunggu operasi selesai
        } catch (e: Exception) {
            // Handle error (misal: logging)
            e.printStackTrace()
        }
    }

    suspend fun updateTaskStatus(taskId: String, completed: Boolean) {
        try {
            taskCollection.document(taskId).update("completed", completed).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun updateTask(taskId: String, name: String, customDate: String) {
        try {
            taskCollection.document(taskId).update(
                mapOf(
                    "name" to name,
                    "customDate" to customDate
                )
            ).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun deleteTask(taskId: String) {
        try {
            taskCollection.document(taskId).delete().await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
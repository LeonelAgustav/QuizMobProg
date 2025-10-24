package com.example.quizmobprog.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizmobprog.data.Task
import com.example.quizmobprog.data.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskListViewModel : ViewModel() {

    private val repository = TaskRepository()

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks = _tasks.asStateFlow() // UI akan membaca dari sini

    init {
        viewModelScope.launch(Dispatchers.IO) {
            // Kita "berlangganan" ke update dari Firestore
            repository.getAllTasks().collect { firestoreList ->
                // Setiap ada data baru dari Firestore, update state kita
                _tasks.value = firestoreList
            }
        }
    }

    fun addTask(taskName: String, customDate: String = "") {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addTask(taskName, customDate)
        }
    }

    fun onTaskCheckedChange(task: Task, isChecked: Boolean) {

        val taskId = task.id ?: return

        _tasks.update { currentTaskList ->
            // Kita buat list baru menggunakan .map
            currentTaskList.map {
                if (it.id == taskId) {
                    it.copy(completed = isChecked)
                } else {
                    it
                }
            }
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.updateTaskStatus(taskId, isChecked)
            } catch (e: Exception) {

            }
        }
    }

    fun updateTask(taskId: String, name: String, customDate: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateTask(taskId, name, customDate)
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteTask(taskId)
        }
    }
}
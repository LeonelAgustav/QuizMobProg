package com.example.quizmobprog.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quizmobprog.data.Task
import com.example.quizmobprog.ui.components.AddTaskDialog
import com.example.quizmobprog.ui.components.DeleteTaskDialog
import com.example.quizmobprog.ui.components.EditTaskDialog
import com.example.quizmobprog.ui.components.TaskListWithAppBar

@Composable
fun TaskListScreen(
    viewModel: TaskListViewModel = viewModel()
) {
    val tasks by viewModel.tasks.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var selectedTask by remember { mutableStateOf<Task?>(null) }

    TaskListWithAppBar(
        tasks = tasks,
        onAddTask = { showDialog = true },
        onTaskCheckedChange = { task, isChecked ->
            viewModel.onTaskCheckedChange(task, isChecked)
        },
        onEditTask = { task ->
            selectedTask = task
            showEditDialog = true
        },
        onDeleteTask = { task ->
            selectedTask = task
            showDeleteDialog = true
        }
    )

        if (showDialog) {
            AddTaskDialog(
                onDismiss = { showDialog = false },
                onAddTask = { taskName, customDate ->
                    viewModel.addTask(taskName, customDate)
                }
            )
        }

        if (showEditDialog && selectedTask != null) {
            EditTaskDialog(
                currentName = selectedTask!!.name,
                currentDate = selectedTask!!.customDate,
                onDismiss = { 
                    showEditDialog = false
                    selectedTask = null
                },
                onUpdateTask = { name, date ->
                    selectedTask?.id?.let { taskId ->
                        viewModel.updateTask(taskId, name, date)
                    }
                    showEditDialog = false
                    selectedTask = null
                }
            )
        }

        if (showDeleteDialog && selectedTask != null) {
            DeleteTaskDialog(
                taskName = selectedTask!!.name,
                onDismiss = { 
                    showDeleteDialog = false
                    selectedTask = null
                },
                onConfirmDelete = {
                    selectedTask?.id?.let { taskId ->
                        viewModel.deleteTask(taskId)
                    }
                    showDeleteDialog = false
                    selectedTask = null
                }
            )
        }
    }

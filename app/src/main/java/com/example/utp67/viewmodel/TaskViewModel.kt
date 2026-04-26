package com.example.utp67.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.utp67.data.Task

class TaskViewModel : ViewModel() {
    private val _tasks = mutableStateListOf<Task>()
    val tasks: List<Task> get() = _tasks

    private var nextId = 1

    fun addTask(title: String, description: String = "") {
        if (title.isNotBlank()) {
            _tasks.add(
                Task(
                    id = nextId++,
                    title = title.trim(),
                    description = description.trim()
                )
            )
        }
    }

    fun toggleTask(id: Int) {
        val index = _tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            _tasks[index] = _tasks[index].copy(isCompleted = !_tasks[index].isCompleted)
        }
    }

    fun deleteTask(id: Int) {
        _tasks.removeIf { it.id == id }
    }

    fun getTaskById(id: Int): Task? {
        return _tasks.find { it.id == id }
    }
}
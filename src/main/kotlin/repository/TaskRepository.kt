package com.example.repository

import com.example.models.Task

object TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(task: Task): Task {
        tasks.add(task)
        return task
    }

    fun getAll(): List<Task> = tasks.toList()
    fun findById(id: Int): Task? = tasks.firstOrNull { it.id == id }

    fun updateTask(updatedTask: Task) {
        val index = tasks.indexOfFirst { it.id == updatedTask.id }
        if (index != -1) {
            tasks[index] = updatedTask
        }
    }

    fun deleteTask(id: Int): Boolean {
        return tasks.removeIf { it.id == id }
    }

    fun getNextId(): Int = nextId++
}
package com.example.service

import com.example.models.Task
import com.example.models.User
import com.example.repository.TaskRepository

class TaskService {

    fun createTask(currentUser: User, title: String, description: String, deadline: String?): Task {
        val task = Task(
            id = TaskRepository.getNextId(),
            title = title,
            description = description,
            authorId = currentUser.id,
            deadline = deadline
        )
        return TaskRepository.addTask(task)
    }

    fun getAllTasks(): List<Task> {
        return TaskRepository.getAll()
    }

    fun changeStatus(currentUser: User, taskId: Int, newStatus: String): Boolean {
        val task = TaskRepository.findById(taskId) ?: return false
        if (!hasWriteAccess(currentUser, task)) return false

        val updatedTask = task.copy(status = newStatus)
        TaskRepository.updateTask(updatedTask)
        return true
    }

    fun deleteTask(currentUser: User, taskId: Int): Boolean {
        val task = TaskRepository.findById(taskId) ?: return false

        if (currentUser.role != "ADMIN" && task.authorId != currentUser.id) {
            return false
        }

        return TaskRepository.deleteTask(taskId)
    }

    private fun hasWriteAccess(user: User, task: Task): Boolean {
        if (user.role == "ADMIN") return true
        if (task.authorId == user.id || task.assigneeId == user.id) return true
        return false
    }
}
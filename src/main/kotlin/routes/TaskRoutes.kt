package com.example.routes

import com.example.models.User
import com.example.repository.UserRepository
import com.example.service.TaskService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.json.*

fun Route.taskRoutes(taskService: TaskService) {

    fun getCurrentUser(call: ApplicationCall): User? {
        val userId = call.request.header("X-User-Id")?.toIntOrNull()
        return userId?.let { UserRepository.findById(it) }
    }

    get("/api/tasks") {
        val user = getCurrentUser(call)
        if (user == null) {
            call.respond(HttpStatusCode.Unauthorized)
            return@get
        }
        call.respond(taskService.getAllTasks())
    }

    post("/api/tasks") {
        val user = getCurrentUser(call)
        if (user == null) {
            call.respond(HttpStatusCode.Unauthorized)
            return@post
        }

        val body = call.receive<JsonObject>()
        val title = body["title"]?.jsonPrimitive?.content ?: ""
        val description = body["description"]?.jsonPrimitive?.content ?: ""
        val deadline = body["deadline"]?.jsonPrimitive?.contentOrNull

        if (title.isBlank()) {
            call.respond(HttpStatusCode.BadRequest, "Title is required")
            return@post
        }

        val task = taskService.createTask(user, title, description, deadline)
        call.respond(HttpStatusCode.Created, task)
    }

    put("/api/tasks/{id}/status") {
        val user = getCurrentUser(call)
        if (user == null) {
            call.respond(HttpStatusCode.Unauthorized)
            return@put
        }

        val taskId = call.parameters["id"]?.toIntOrNull()
        val body = call.receive<JsonObject>()
        val newStatus = body["status"]?.jsonPrimitive?.content

        if (taskId == null || newStatus == null) {
            call.respond(HttpStatusCode.BadRequest)
            return@put
        }

        if (taskService.changeStatus(user, taskId, newStatus)) {
            call.respond(HttpStatusCode.OK)
        } else {
            call.respond(HttpStatusCode.Forbidden, mapOf("error" to "Нет прав на изменение статуса"))
        }
    }

    delete("/api/tasks/{id}") {
        val user = getCurrentUser(call)
        if (user == null) {
            call.respond(HttpStatusCode.Unauthorized)
            return@delete
        }

        val taskId = call.parameters["id"]?.toIntOrNull()
        if (taskId == null) {
            call.respond(HttpStatusCode.BadRequest)
            return@delete
        }

        val success = taskService.deleteTask(user, taskId)
        if (success) {
            call.respond(HttpStatusCode.OK)
        } else {
            call.respond(HttpStatusCode.Forbidden, mapOf("error" to "Удалять можно только свои задачи. Обратитесь к администратору."))
        }
    }
}
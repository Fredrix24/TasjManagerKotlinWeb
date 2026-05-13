package com.example.routes

import com.example.repository.UserRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.authRoutes() {
    get("/api/users") {
        call.respond(UserRepository.getAll())
    }

    post("/api/login/{id}") {
        val id = call.parameters["id"]?.toIntOrNull()
        val user = id?.let { UserRepository.login(it) }
        if (user != null) {
            call.respond(user)
        } else {
            call.respond(HttpStatusCode.Unauthorized, "User not found")
        }
    }
}
package com.example

import com.example.routes.*
import com.example.service.TaskService
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.routing.*
import io.ktor.server.response.*
import io.ktor.server.http.content.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import java.io.File

fun main() {
    embeddedServer(Netty, port = 8080) {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
            })
        }

        routing {
            authRoutes()
            taskRoutes(TaskService())

            staticFiles("/static", File("src/main/resources/static"))

            get("/") {
                call.respondRedirect("/static/index.html")
            }
        }
    }.start(wait = true)
}
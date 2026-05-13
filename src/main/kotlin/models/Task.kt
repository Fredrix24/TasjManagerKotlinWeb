package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val status: String = "TODO",
    val deadline: String? = null,
    val authorId: Int,
    val assigneeId: Int? = null
)
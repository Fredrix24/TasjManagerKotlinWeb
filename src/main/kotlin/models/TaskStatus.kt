package com.example.models

enum class TaskStatus(val description: String) {
    TODO("К выполнению"),
    IN_PROGRESS("В работе"),
    DONE("Выполнена"),
    CANCELLED("Отменена")
}
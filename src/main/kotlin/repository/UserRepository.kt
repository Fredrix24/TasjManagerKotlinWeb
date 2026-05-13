package com.example.repository

import com.example.models.User

object UserRepository {
    private val users = mutableListOf<User>()
    private var nextId = 1

    init {
        seedUsers()
    }

    fun addUser(name: String, role: String): User {
        val user = User(nextId++, name, role)
        users.add(user)
        return user
    }

    fun findById(id: Int): User? = users.firstOrNull { it.id == id }
    fun getAll(): List<User> = users.toList()
    fun login(id: Int): User? = findById(id)

    private fun seedUsers() {
        addUser("Анна", "ADMIN")
        addUser("Петя", "USER")
    }
}
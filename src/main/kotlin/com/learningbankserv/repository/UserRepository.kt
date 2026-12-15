package com.learningbankserv.repository

import com.learningbankserv.model.user.User

object UserRepository {

    private val users: MutableList<User> = mutableListOf()

    fun createUser(user: User) {
        users.add(user)
    }

    fun findUserById(userId: String): User? {
        return users.find { it.userId == userId }
    }

    fun isUserExists(userId: String): Boolean {
        return users.any { it.userId == userId }
    }

    fun deleteUserById(userId: String): Boolean {
        return users.removeIf { it.userId == userId }
    }
}

package com.learningbankserv.service

import com.learningbankserv.model.user.CreateUserRequest
import com.learningbankserv.model.user.User
import com.learningbankserv.repository.UserRepository
import java.util.UUID

object UserService {

    private val usersRepository: UserRepository = UserRepository

    fun createUser(request: CreateUserRequest) {
        val userId = UUID.randomUUID().toString()
        val freshUser = User(userId, request.name, request.email, request.address, request.phoneNumber)
        usersRepository.createUser(freshUser)
    }

    fun findUserById(userId: String): User? {
        return usersRepository.findUserById(userId)
    }

    fun deleteUserById(userId: String): Boolean {
        return usersRepository.deleteUserById(userId)
    }
}

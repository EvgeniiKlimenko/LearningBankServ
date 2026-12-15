package com.learningbankserv.model.user

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserRequest(
    val name: String,
    val email: String,
    val address: String,
    val phoneNumber: String)

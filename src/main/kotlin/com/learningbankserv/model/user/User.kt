package com.learningbankserv.model.user

import com.learningbankserv.model.deposit.Deposit
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val userId: String,
    val name: String,
    val email: String,
    val address: String,
    val phoneNumber: String,
    val depositList: MutableList<Deposit> = mutableListOf()
)

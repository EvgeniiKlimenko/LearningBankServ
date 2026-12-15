package com.learningbankserv.model.deposit

import kotlinx.serialization.Serializable

@Serializable
data class Deposit(
    val depositId: String,
    val ownerId: String,
    val amount: Double,
    val date: String
)

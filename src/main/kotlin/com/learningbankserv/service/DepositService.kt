package com.learningbankserv.service

import com.learningbankserv.model.deposit.CreateDepositRequest
import com.learningbankserv.model.deposit.Deposit
import com.learningbankserv.repository.DepositRepository
import java.util.UUID

object DepositService {

    fun createDeposit(userId: String, request: CreateDepositRequest) {
        val depositId = UUID.randomUUID().toString()
        val freshDeposit = Deposit(depositId, userId, request.amount, request.date)
        DepositRepository.createDeposit(freshDeposit)
    }

    fun findDepositsByUserId(userId: String): List<Deposit> {
        return DepositRepository.findDepositsByUserId(userId)
    }

    fun deleteDepositById(depositId: String): Boolean {
        return DepositRepository.deleteDepositById(depositId)
    }
}

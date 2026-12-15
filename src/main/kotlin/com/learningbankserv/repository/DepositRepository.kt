package com.learningbankserv.repository

import com.learningbankserv.model.deposit.Deposit

object DepositRepository {

    private val deposits: MutableList<Deposit> = mutableListOf()

    fun createDeposit(deposit: Deposit) {
        deposits.add(deposit)
    }

    fun findDepositsByUserId(userId: String): List<Deposit> {
        return deposits.filter { it.ownerId == userId }
    }

    fun isDepositExists(depositId: String): Boolean {
        return deposits.any { it.depositId == depositId }
    }

    fun deleteDepositById(depositId: String): Boolean {
        return deposits.removeIf { it.depositId == depositId }
    }

}

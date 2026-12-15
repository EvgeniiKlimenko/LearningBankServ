package com.learningbankserv.model.deposit

data class DepositDeleteRequest(val depositId: String, val closedAtAddress: String, val reason: String)

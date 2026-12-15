package com.learningbankserv.model.deposit

data class CreateDepositRequest(val amount: Double, val date: String, val bankAddress: String, val note: String)

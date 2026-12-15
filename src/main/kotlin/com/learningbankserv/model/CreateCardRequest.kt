package com.learningbankserv.model

data class CreateCardRequest(val cardId: String, val bindUserId: String, val bindDepositId: String, val cardNumber: String, val cardExpirationDate: String)

package com.learningbankserv.routs

import com.learningbankserv.model.deposit.CreateDepositRequest
import com.learningbankserv.model.deposit.DepositDeleteRequest
import com.learningbankserv.repository.DepositRepository
import com.learningbankserv.repository.UserRepository
import com.learningbankserv.service.DepositService
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import io.ktor.server.application.call
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.post

fun Route.depositRoutes() {

    route("/deposit") {

        get("/{userId}") {
            val userId = call.parameters["userId"]
            if (userId == null) {
                call.respond("User ID is missing")
                return@get
            }

            val deposit = DepositService.findDepositsByUserId(userId)

            if (deposit.isNotEmpty()) {
                call.respond(deposit)
            } else {
                call.respond("Deposit not found")
            }
        }

        post("/{userId}") {
            val userId = call.parameters["userId"]
            if(userId == null) {
                call.respond("User ID is missing or incorrect")
                return@post
            }
            val isUserExists = UserRepository.isUserExists(call.parameters["userId"]!!)
            if (!isUserExists) {
                call.respond("User not found")
                return@post
            }

            val request = call.receive<CreateDepositRequest>()
            DepositService.createDeposit(userId, request)
            call.respond("Deposit created successfully")
        }

        delete("/{userId}") {
            val userId = call.parameters["userId"]
            if (userId == null) {
                call.respond("User ID is missing or incorrect")
                return@delete
            }
            val request = call.receive<DepositDeleteRequest>()
            val depositId = request.depositId

            if(!DepositRepository.isDepositExists(depositId)) {
                call.respond("Deposit not found for user")
                return@delete
            }

            val isDeleted = DepositService.deleteDepositById(depositId)

            if (isDeleted) {
                call.respond("Deposit deleted successfully")
            } else {
                call.respond("Deposit not found or can not be deleted")
            }
        }

    }
}
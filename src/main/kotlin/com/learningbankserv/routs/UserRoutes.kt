package com.learningbankserv.routs

import com.learningbankserv.model.user.CreateUserRequest
import com.learningbankserv.service.UserService
import io.ktor.server.application.call
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.userRoutes() {

    route("/user") {

        get("/health") {
            call.respond("Service works OK")
        }

        get("/{id}") {
            val userId = call.parameters["id"]
            if (userId == null) {
                call.respond("User ID is missing")
                return@get
            }

            val user = UserService.findUserById(userId)

            if (user != null) {
                call.respond(user)
            } else {
                call.respond("User not found")
            }
        }

        post {
            val request = call.receive<CreateUserRequest>()
            UserService.createUser(request)
            call.respond("User created successfully")
        }

        delete("/{id}") {
            val userId = call.parameters["id"]
            if (userId == null) {
                call.respond("User ID is missing")
                return@delete
            }

            val isDeleted = UserService.deleteUserById(userId)

            if (isDeleted) {
                call.respond("User deleted successfully")
            } else {
                call.respond("User not found or can not be deleted")
            }
        }
    }
}

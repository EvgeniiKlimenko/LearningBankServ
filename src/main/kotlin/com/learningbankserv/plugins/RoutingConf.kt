package com.learningbankserv.plugins

import com.learningbankserv.routs.userRoutes
import io.ktor.server.application.Application
import io.ktor.server.routing.routing

fun Application.configureRouting() {
    routing {
        userRoutes()
        // deposit routes
        // card routes
    }
}

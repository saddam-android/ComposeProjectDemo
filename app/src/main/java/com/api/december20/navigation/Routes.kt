package com.api.december20.navigation

sealed class Routes(val rout: String) {
    object FeedHomeScreen: Routes("FeedHomeScreen")
    object FeedWelcomeScreen: Routes("FeedWelcome/{feedJson}"){
        fun createRout(feedJson: String) = "FeedWelcome/$feedJson"
    }
    object RegistrationScreen: Routes("RegistrationScreen")
    object RegistrationWelcome: Routes("RegistrationScreen/{name}/{email}/{phone}/{password}"){
        fun createRout(name: String,email: String,phone: String,password: String) = "RegistrationScreen/$name/$email/$phone/$password"
    }
}
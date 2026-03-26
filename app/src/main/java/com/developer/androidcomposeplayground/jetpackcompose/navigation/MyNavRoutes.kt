package com.developer.androidcomposeplayground.jetpackcompose.navigation

import kotlinx.serialization.Serializable

//sealed class creates restricted hierarchy
// So its subclasses in the same file
// Each subclass of sealed class can have its own data and behaviour.

@Serializable
sealed class MyNavRoutes {
    @Serializable
    object LoginScreen : MyNavRoutes()
    @Serializable
    object HomeScreen : MyNavRoutes()
@Serializable
data class WelcomeScreen(val username: String) : MyNavRoutes()
}



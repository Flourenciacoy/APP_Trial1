package com.example.myapplication

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object LoginScreen : Screen()
    
    @Serializable
    data object Screen1 : Screen()

    @Serializable
    data object Screen2 : Screen()

    @Serializable
    data object Screen3 : Screen()
}

package com.example.toroloquendogym.Modelo

import java.util.Date

enum class Usertype  {
    Administrator,
    Trainer,
    User
}

data class User(
    val id: String,
    val name: String,
    val lastName: String,
    val userName: String,
    val email: String,
    val password: String,
    val birthDate: Date,
    val userType: Usertype,
    val workouts: List<Workout> = emptyList()
)
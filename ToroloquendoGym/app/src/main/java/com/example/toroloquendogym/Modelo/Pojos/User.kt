package com.example.toroloquendogym.Modelo.Pojos

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.Date

enum class Usertype  {
    trainer,
    user
}

@Parcelize
data class User(
    val id: String,
    val name: String,
    val lastName: String,
    val userName: String,
    val email: String,
    val password: String,
    val birthDate: Date?,
    val userType: Usertype,
    val workouts: MutableList<Workout>?
) : Parcelable
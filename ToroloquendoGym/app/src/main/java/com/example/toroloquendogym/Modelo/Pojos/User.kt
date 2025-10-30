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
    val izena: String,
    val abizena: String,
    val erabiltzailea: String,
    val email: String,
    val pasahitza: String,
    val jaioteData: Date?,
    val userType: Usertype,
    val erabiltzaileMaila: Int,
    val workouts: MutableList<Workout>?
) : Parcelable
package com.example.toroloquendogym.Modelo.Pojos

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Work(
    val id: String,
    val izena: String,
    val denbora: Double,
    val url: String,
    val deskribapena: String,
    val errepikamenak: Int,
    val serieak: Int,
    val deskantsua: Int
): Parcelable

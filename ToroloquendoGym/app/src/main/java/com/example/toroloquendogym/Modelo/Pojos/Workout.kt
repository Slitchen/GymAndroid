package com.example.toroloquendogym.Modelo.Pojos

import android.R
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize
import java.util.Date

enum class Level {
    hasiberria,
    tarteko,
    aurreratua
}
@Parcelize
data class Workout(
    val id: String,
    val izena: String,
    val level: Level,
    val denbora_tot: Double,
    val denbora_aurrekusita: Double,
    val urlArgazkia: String,
    val urlBideo: String,
    val data: Date?,
    val egindako_ariketaren_portzentai: Int,
    val ariketak: MutableList<Work>?
) : Parcelable
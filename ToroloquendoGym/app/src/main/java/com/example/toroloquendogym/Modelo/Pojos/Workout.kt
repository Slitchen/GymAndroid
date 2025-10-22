package com.example.toroloquendogym.Modelo.Pojos

import java.util.Date

enum class Level {
    hasiberria,
    tarteko,
    aurreratua
}

data class Workout(
    val id: String,
    val nombre: String,
    val level: Level,
    val denbora_tot: Double,
    val tiempo_pre: Double,
    val data: Date,
    val ejercicio_comple: String,
    val ariketak: MutableList<Work>
)
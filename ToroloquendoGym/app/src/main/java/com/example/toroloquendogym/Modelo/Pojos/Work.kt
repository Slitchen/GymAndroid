package com.example.toroloquendogym.Modelo.Pojos

data class Work(
    val id: String,
    val nombre: String,
    val tiempo: Double,
    val url: String,
    val descripcion: String,
    val repeticiones: Int,
    val series: Int,
    val descanso: Int
)

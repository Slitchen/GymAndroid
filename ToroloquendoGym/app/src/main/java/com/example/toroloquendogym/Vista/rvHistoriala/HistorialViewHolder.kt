package com.example.toroloquendogym.Vista.rvHistoriala


import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.toroloquendogym.Modelo.Pojos.Workout
import com.example.toroloquendogym.R

import android.widget.ProgressBar
import java.text.SimpleDateFormat
import java.util.Locale

class HistorialViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
    private val tvNombre = view.findViewById<TextView>(R.id.tvNombre)
    private val tvNivel = view.findViewById<TextView>(R.id.tvNivel)
    private val tvTiempoTotal = view.findViewById<TextView>(R.id.tvTiempoTotal)
    private val tvTiempoPrevisto = view.findViewById<TextView>(R.id.tvTiempoPrevisto)
    private val tvFecha = view.findViewById<TextView>(R.id.tvFecha)
    private val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
    private val tvPorcentaje = view.findViewById<TextView>(R.id.tvPorcentaje)

    fun render(historial: Workout) {
        tvTitle.text = historial.izena
        tvNombre.text = historial.izena
        tvNivel.text = historial.level.toString()
        tvTiempoTotal.text = historial.denbora_tot.toString()
        tvTiempoPrevisto.text = historial.denbora_aurrekusita.toString()

        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        tvFecha.text = dateFormat.format(historial.data)
        progressBar.progress = historial.egindako_ariketaren_portzentai
        tvPorcentaje.text = "${historial.egindako_ariketaren_portzentai}%"
    }
}
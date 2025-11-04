package com.example.toroloquendogym.Vista.rvHistoriala


import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.toroloquendogym.Modelo.Pojos.Workout
import com.example.toroloquendogym.R

import android.widget.ProgressBar
import androidx.core.content.ContextCompat.startActivity
import com.squareup.picasso.Picasso
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.core.net.toUri

class HistorialViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
    private val tvNombre = view.findViewById<TextView>(R.id.tvNombre)
    private val tvNivel = view.findViewById<TextView>(R.id.tvNivel)
    private val tvTiempoTotal = view.findViewById<TextView>(R.id.tvTiempoTotal)
    private val tvTiempoPrevisto = view.findViewById<TextView>(R.id.tvTiempoPrevisto)
    private val tvFecha = view.findViewById<TextView>(R.id.tvFecha)
    private val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
    private val tvPorcentaje = view.findViewById<TextView>(R.id.tvPorcentaje)
    private val ivWorkoutImage = view.findViewById<ImageView>(R.id.ivWorkoutImage)

    fun render(historial: Workout) {
        tvTitle.text = historial.izena
        tvNombre.text = historial.izena
        tvNivel.text = historial.level.toString()
        tvTiempoTotal.text = historial.denbora_tot.toString()
        tvTiempoPrevisto.text = historial.denbora_aurrekusita.toString()
        // Limpiar imagen previa
        ivWorkoutImage.setImageDrawable(null)
        ivWorkoutImage.setOnClickListener(null)

        // Cargar la nueva imagen
        if (historial.urlArgazkia.isNotEmpty()) {
            Picasso.get().load(historial.urlArgazkia).into(ivWorkoutImage)
        }

        // Configurar click si hay video
        if (historial.urlBideo.isNotEmpty()) {
            ivWorkoutImage.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, historial.urlBideo.toUri())
                it.context.startActivity(intent)
            }
        }
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        tvFecha.text = dateFormat.format(historial.data)
        progressBar.progress = historial.egindako_ariketaren_portzentai
        tvPorcentaje.text = "${historial.egindako_ariketaren_portzentai}%"
    }
}
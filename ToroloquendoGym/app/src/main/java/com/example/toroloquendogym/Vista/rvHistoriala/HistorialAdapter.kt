package com.example.toroloquendogym.Vista.rvHistoriala

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.toroloquendogym.Modelo.Pojos.Workout
import com.example.toroloquendogym.R

class HistorialAdapter(
    private val historial: MutableList<Workout> = mutableListOf()
) : RecyclerView.Adapter<HistorialViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistorialViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.activity_item_historial, parent, false)
        return HistorialViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistorialViewHolder, position: Int) {
        val item = historial.getOrNull(position)
        if (item != null) holder.render(item)
    }

    override fun getItemCount(): Int = historial.size

    fun updateData(newList: List<Workout>) {
        historial.clear()
        historial.addAll(newList)
        notifyDataSetChanged()
    }

}
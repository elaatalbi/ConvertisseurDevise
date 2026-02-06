package com.example.convertisseurdevise.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.convertisseurdevise.data.model.CoursDevise
import com.example.convertisseurdevise.databinding.ItemCoursBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CoursAdapter : ListAdapter<CoursDevise, CoursAdapter.CoursViewHolder>(CoursComparator()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoursViewHolder {
        val binding = ItemCoursBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CoursViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: CoursViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)
    }
    
    class CoursViewHolder(private val binding: ItemCoursBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(cours: CoursDevise) {
            binding.tvDeviseCode.text = cours.codeDevise
            binding.tvCours.text = String.format("%.4f TND", cours.coursParRapportTND)
            
            val dateFormat = SimpleDateFormat("HH:mm", Locale.FRENCH)
            binding.tvDate.text = dateFormat.format(Date(cours.date))
            
            if (cours.variation != 0.0) {
                val variationText = if (cours.variation > 0) {
                    "↑ +%.2f%%".format(cours.variation)
                } else {
                    "↓ %.2f%%".format(cours.variation)
                }
                binding.tvVariation.text = variationText
                
                val color = if (cours.variation > 0) Color.GREEN else Color.RED
                binding.tvVariation.setTextColor(color)
            } else {
                binding.tvVariation.text = "—"
                binding.tvVariation.setTextColor(Color.GRAY)
            }
        }
    }
    
    class CoursComparator : DiffUtil.ItemCallback<CoursDevise>() {
        override fun areItemsTheSame(oldItem: CoursDevise, newItem: CoursDevise): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: CoursDevise, newItem: CoursDevise): Boolean {
            return oldItem == newItem
        }
    }
}

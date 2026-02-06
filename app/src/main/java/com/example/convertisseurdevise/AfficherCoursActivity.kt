package com.example.convertisseurdevise

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.convertisseurdevise.databinding.ActivityAfficherCoursBinding
import com.example.convertisseurdevise.ui.adapter.CoursAdapter
import com.example.convertisseurdevise.ui.viewmodel.DeviseViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AfficherCoursActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAfficherCoursBinding
    private lateinit var viewModel: DeviseViewModel
    private lateinit var adapter: CoursAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAfficherCoursBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.title = "Cours des Devises"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        viewModel = ViewModelProvider(this)[DeviseViewModel::class.java]
        
        setupRecyclerView()
        setupDateDisplay()
        loadCours()
    }
    
    private fun setupRecyclerView() {
        adapter = CoursAdapter()
        binding.recyclerViewCours.adapter = adapter
        binding.recyclerViewCours.layoutManager = LinearLayoutManager(this)
    }
    
    private fun setupDateDisplay() {
        val currentDate = Calendar.getInstance().time
        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.FRENCH)
        binding.tvDate.text = "Cours du ${dateFormat.format(currentDate)}"
    }
    
    private fun loadCours() {
        val startOfDay = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
        
        val endOfDay = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }.timeInMillis
        
        viewModel.getCoursByDate(startOfDay, endOfDay).observe(this) { coursList ->
            adapter.submitList(coursList)
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

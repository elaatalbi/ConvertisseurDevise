package com.example.convertisseurdevise

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.convertisseurdevise.data.model.CoursDevise
import com.example.convertisseurdevise.databinding.ActivityMajCoursBinding
import com.example.convertisseurdevise.ui.viewmodel.DeviseViewModel
import java.util.Calendar

class MajCoursActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMajCoursBinding
    private lateinit var viewModel: DeviseViewModel
    private var selectedDeviseCode: String? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMajCoursBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.title = "Mettre à jour le Cours"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        viewModel = ViewModelProvider(this)[DeviseViewModel::class.java]
        
        setupSpinner()
        setupClickListeners()
    }
    
    private fun setupSpinner() {
        viewModel.allDevises.observe(this) { devises ->
            val deviseNames = devises.map { "${it.drapeau} ${it.code} - ${it.designation}" }
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, deviseNames)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerDevise.adapter = adapter
            
            binding.spinnerDevise.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    selectedDeviseCode = devises[position].code
                }
                
                override fun onNothingSelected(parent: AdapterView<*>?) {
                    selectedDeviseCode = null
                }
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.btnSauvegarderCours.setOnClickListener {
            saveCours()
        }
        
        binding.btnAnnuler.setOnClickListener {
            finish()
        }
    }
    
    private fun saveCours() {
        val coursStr = binding.etCours.text.toString().trim()
        
        if (selectedDeviseCode == null) {
            Toast.makeText(this, "Veuillez sélectionner une devise", Toast.LENGTH_SHORT).show()
            return
        }
        
        if (coursStr.isEmpty()) {
            binding.etCours.error = "Le cours est requis"
            return
        }
        
        val cours = coursStr.toDoubleOrNull()
        if (cours == null || cours <= 0) {
            binding.etCours.error = "Le cours doit être un nombre positif"
            return
        }
        
        val currentDate = Calendar.getInstance().timeInMillis
        val coursDevise = CoursDevise(
            codeDevise = selectedDeviseCode!!,
            coursParRapportTND = cours,
            date = currentDate
        )
        
        viewModel.insertCours(coursDevise)
        
        Toast.makeText(this, "Cours mis à jour avec succès", Toast.LENGTH_SHORT).show()
        finish()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

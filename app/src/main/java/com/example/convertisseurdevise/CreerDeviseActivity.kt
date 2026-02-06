package com.example.convertisseurdevise

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.convertisseurdevise.data.model.Devise
import com.example.convertisseurdevise.databinding.ActivityCreerDeviseBinding
import com.example.convertisseurdevise.ui.viewmodel.DeviseViewModel

class CreerDeviseActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityCreerDeviseBinding
    private lateinit var viewModel: DeviseViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreerDeviseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.title = "Créer une Devise"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        viewModel = ViewModelProvider(this)[DeviseViewModel::class.java]
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnSauvegarder.setOnClickListener {
            saveDevise()
        }
        
        binding.btnAnnuler.setOnClickListener {
            finish()
        }
    }
    
    private fun saveDevise() {
        val code = binding.etCode.text.toString().trim().uppercase()
        val designation = binding.etDesignation.text.toString().trim()
        val nombreStr = binding.etNombre.text.toString().trim()
        val drapeau = binding.etDrapeau.text.toString().trim()
        
        if (code.isEmpty()) {
            binding.etCode.error = "Le code est requis"
            return
        }
        
        if (code.length != 3) {
            binding.etCode.error = "Le code doit contenir 3 caractères (ex: USD)"
            return
        }
        
        if (designation.isEmpty()) {
            binding.etDesignation.error = "La désignation est requise"
            return
        }
        
        if (nombreStr.isEmpty()) {
            binding.etNombre.error = "Le nombre est requis"
            return
        }
        
        val nombre = nombreStr.toIntOrNull()
        if (nombre == null || nombre <= 0) {
            binding.etNombre.error = "Le nombre doit être un entier positif"
            return
        }
        
        if (drapeau.isEmpty()) {
            binding.etDrapeau.error = "Le drapeau est requis (emoji)"
            return
        }
        
        val devise = Devise(code, designation, nombre, drapeau)
        viewModel.insertDevise(devise)
        
        Toast.makeText(this, "Devise créée avec succès", Toast.LENGTH_SHORT).show()
        finish()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

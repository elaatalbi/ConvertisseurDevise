package com.example.convertisseurdevise

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.convertisseurdevise.databinding.ActivityMainBinding
import com.example.convertisseurdevise.ui.viewmodel.DeviseViewModel

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: DeviseViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        viewModel = ViewModelProvider(this)[DeviseViewModel::class.java]
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnCreerDevise.setOnClickListener {
            val intent = Intent(this, CreerDeviseActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnMajCours.setOnClickListener {
            val intent = Intent(this, MajCoursActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnAfficherCours.setOnClickListener {
            val intent = Intent(this, AfficherCoursActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnConversion.setOnClickListener {
            val intent = Intent(this, ConversionActivity::class.java)
            startActivity(intent)
        }
    }
}

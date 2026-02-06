package com.example.convertisseurdevise

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.convertisseurdevise.databinding.ActivityConversionBinding
import com.example.convertisseurdevise.ui.viewmodel.DeviseViewModel
import kotlinx.coroutines.launch

class ConversionActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityConversionBinding
    private lateinit var viewModel: DeviseViewModel
    private var deviseSourceCode: String? = null
    private var deviseDestCode: String? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConversionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.title = "Conversion de Devises"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        viewModel = ViewModelProvider(this)[DeviseViewModel::class.java]
        
        setupSpinners()
        setupTextWatcher()
        setupClickListeners()
    }
    
    private fun setupSpinners() {
        viewModel.allDevises.observe(this) { devises ->
            val deviseNames = devises.map { "${it.drapeau} ${it.code}" }
            
            val adapterSource = ArrayAdapter(this, android.R.layout.simple_spinner_item, deviseNames)
            adapterSource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerDeviseSource.adapter = adapterSource
            
            binding.spinnerDeviseSource.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    deviseSourceCode = devises[position].code
                    performConversion()
                }
                
                override fun onNothingSelected(parent: AdapterView<*>?) {
                    deviseSourceCode = null
                }
            }
            
            val adapterDest = ArrayAdapter(this, android.R.layout.simple_spinner_item, deviseNames)
            adapterDest.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerDeviseDest.adapter = adapterDest
            
            binding.spinnerDeviseDest.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    deviseDestCode = devises[position].code
                    performConversion()
                }
                
                override fun onNothingSelected(parent: AdapterView<*>?) {
                    deviseDestCode = null
                }
            }
        }
    }
    
    private fun setupTextWatcher() {
        binding.etMontantSource.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                performConversion()
            }
        })
    }
    
    private fun setupClickListeners() {
        binding.btnInverser.setOnClickListener {
            inverserDevises()
        }
    }
    
    private fun performConversion() {
        val montantStr = binding.etMontantSource.text.toString().trim()
        
        if (montantStr.isEmpty() || deviseSourceCode == null || deviseDestCode == null) {
            binding.tvResultat.text = "---"
            return
        }
        
        val montant = montantStr.toDoubleOrNull()
        if (montant == null || montant < 0) {
            binding.tvResultat.text = "Montant invalide"
            return
        }
        
        lifecycleScope.launch {
            try {
                val coursSource = viewModel.getLatestCoursByCode(deviseSourceCode!!)
                val coursDest = viewModel.getLatestCoursByCode(deviseDestCode!!)
                
                if (coursSource == null || coursDest == null) {
                    binding.tvResultat.text = "Cours non disponible"
                    return@launch
                }
                
                val montantEnTND = montant * coursSource.coursParRapportTND
                val montantConverti = montantEnTND / coursDest.coursParRapportTND
                
                binding.tvResultat.text = String.format("%.2f %s", montantConverti, deviseDestCode)
                
                val tauxChange = coursSource.coursParRapportTND / coursDest.coursParRapportTND
                binding.tvTauxChange.text = String.format("1 %s = %.4f %s", deviseSourceCode, tauxChange, deviseDestCode)
                
            } catch (e: Exception) {
                binding.tvResultat.text = "Erreur de conversion"
                Toast.makeText(this@ConversionActivity, "Erreur: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun inverserDevises() {
        val sourcePosition = binding.spinnerDeviseSource.selectedItemPosition
        val destPosition = binding.spinnerDeviseDest.selectedItemPosition
        
        binding.spinnerDeviseSource.setSelection(destPosition)
        binding.spinnerDeviseDest.setSelection(sourcePosition)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

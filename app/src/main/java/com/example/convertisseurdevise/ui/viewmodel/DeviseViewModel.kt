package com.example.convertisseurdevise.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.convertisseurdevise.data.DeviseDatabase
import com.example.convertisseurdevise.data.model.CoursDevise
import com.example.convertisseurdevise.data.model.Devise
import com.example.convertisseurdevise.data.repository.DeviseRepository
import kotlinx.coroutines.launch

class DeviseViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: DeviseRepository
    val allDevises: LiveData<List<Devise>>
    val allCours: LiveData<List<CoursDevise>>
    
    init {
        val deviseDao = DeviseDatabase.getDatabase(application, viewModelScope).deviseDao()
        val coursDeviseDao = DeviseDatabase.getDatabase(application, viewModelScope).coursDeviseDao()
        repository = DeviseRepository(deviseDao, coursDeviseDao)
        allDevises = repository.allDevises
        allCours = repository.allCours
    }
    
    fun insertDevise(devise: Devise) = viewModelScope.launch {
        repository.insertDevise(devise)
    }
    
    fun updateDevise(devise: Devise) = viewModelScope.launch {
        repository.updateDevise(devise)
    }
    
    fun deleteDevise(devise: Devise) = viewModelScope.launch {
        repository.deleteDevise(devise)
    }
    
    suspend fun getDeviseByCode(code: String): Devise? {
        return repository.getDeviseByCode(code)
    }
    
    fun insertCours(cours: CoursDevise) = viewModelScope.launch {
        repository.insertCours(cours)
    }
    
    fun updateCours(cours: CoursDevise) = viewModelScope.launch {
        repository.updateCours(cours)
    }
    
    fun deleteCours(cours: CoursDevise) = viewModelScope.launch {
        repository.deleteCours(cours)
    }
    
    suspend fun getLatestCoursByCode(code: String): CoursDevise? {
        return repository.getLatestCoursByCode(code)
    }
    
    suspend fun getCoursByCodeAndDateRange(code: String, startDate: Long, endDate: Long): List<CoursDevise> {
        return repository.getCoursByCodeAndDateRange(code, startDate, endDate)
    }
    
    fun getCoursByDate(startDate: Long, endDate: Long): LiveData<List<CoursDevise>> {
        return repository.getCoursByDate(startDate, endDate)
    }
}

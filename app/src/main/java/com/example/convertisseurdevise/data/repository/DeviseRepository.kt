package com.example.convertisseurdevise.data.repository

import androidx.lifecycle.LiveData
import com.example.convertisseurdevise.data.dao.CoursDeviseDao
import com.example.convertisseurdevise.data.dao.DeviseDao
import com.example.convertisseurdevise.data.model.CoursDevise
import com.example.convertisseurdevise.data.model.Devise

class DeviseRepository(private val deviseDao: DeviseDao, private val coursDeviseDao: CoursDeviseDao) {
    
    val allDevises: LiveData<List<Devise>> = deviseDao.getAllDevises()
    
    suspend fun insertDevise(devise: Devise) {
        deviseDao.insert(devise)
    }
    
    suspend fun updateDevise(devise: Devise) {
        deviseDao.update(devise)
    }
    
    suspend fun deleteDevise(devise: Devise) {
        deviseDao.delete(devise)
    }
    
    suspend fun getDeviseByCode(code: String): Devise? {
        return deviseDao.getDeviseByCode(code)
    }
    
    val allCours: LiveData<List<CoursDevise>> = coursDeviseDao.getAllCours()
    
    suspend fun insertCours(cours: CoursDevise) {
        val previousCours = coursDeviseDao.getLatestCoursByCode(cours.codeDevise)
        val variation = if (previousCours != null) {
            ((cours.coursParRapportTND - previousCours.coursParRapportTND) / previousCours.coursParRapportTND) * 100
        } else {
            0.0
        }
        
        val coursWithVariation = cours.copy(variation = variation)
        coursDeviseDao.insert(coursWithVariation)
    }
    
    suspend fun updateCours(cours: CoursDevise) {
        coursDeviseDao.update(cours)
    }
    
    suspend fun deleteCours(cours: CoursDevise) {
        coursDeviseDao.delete(cours)
    }
    
    suspend fun getLatestCoursByCode(code: String): CoursDevise? {
        return coursDeviseDao.getLatestCoursByCode(code)
    }
    
    suspend fun getCoursByCodeAndDateRange(code: String, startDate: Long, endDate: Long): List<CoursDevise> {
        return coursDeviseDao.getCoursByCodeAndDateRange(code, startDate, endDate)
    }
    
    fun getCoursByDate(startDate: Long, endDate: Long): LiveData<List<CoursDevise>> {
        return coursDeviseDao.getCoursByDate(startDate, endDate)
    }
    
    suspend fun getLastTwoCoursByCode(code: String): List<CoursDevise> {
        return coursDeviseDao.getLastTwoCoursByCode(code)
    }
}

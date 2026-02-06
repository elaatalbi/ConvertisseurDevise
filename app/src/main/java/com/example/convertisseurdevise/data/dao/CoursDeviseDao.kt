package com.example.convertisseurdevise.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.convertisseurdevise.data.model.CoursDevise

@Dao
interface CoursDeviseDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cours: CoursDevise)
    
    @Update
    suspend fun update(cours: CoursDevise)
    
    @Delete
    suspend fun delete(cours: CoursDevise)
    
    @Query("SELECT * FROM cours_devises ORDER BY date DESC")
    fun getAllCours(): LiveData<List<CoursDevise>>
    
    @Query("SELECT * FROM cours_devises WHERE codeDevise = :code ORDER BY date DESC LIMIT 1")
    suspend fun getLatestCoursByCode(code: String): CoursDevise?
    
    @Query("SELECT * FROM cours_devises WHERE codeDevise = :code AND date >= :startDate AND date <= :endDate ORDER BY date DESC")
    suspend fun getCoursByCodeAndDateRange(code: String, startDate: Long, endDate: Long): List<CoursDevise>
    
    @Query("SELECT * FROM cours_devises WHERE date >= :startDate AND date <= :endDate ORDER BY date DESC")
    fun getCoursByDate(startDate: Long, endDate: Long): LiveData<List<CoursDevise>>
    
    @Query("SELECT * FROM cours_devises WHERE codeDevise = :code ORDER BY date DESC LIMIT 2")
    suspend fun getLastTwoCoursByCode(code: String): List<CoursDevise>
    
    @Query("DELETE FROM cours_devises")
    suspend fun deleteAll()
}

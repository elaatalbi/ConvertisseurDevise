package com.example.convertisseurdevise.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.convertisseurdevise.data.model.Devise

@Dao
interface DeviseDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(devise: Devise)
    
    @Update
    suspend fun update(devise: Devise)
    
    @Delete
    suspend fun delete(devise: Devise)
    
    @Query("SELECT * FROM devises ORDER BY designation ASC")
    fun getAllDevises(): LiveData<List<Devise>>
    
    @Query("SELECT * FROM devises WHERE code = :code")
    suspend fun getDeviseByCode(code: String): Devise?
    
    @Query("DELETE FROM devises")
    suspend fun deleteAll()
}

package com.example.convertisseurdevise.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.convertisseurdevise.data.dao.CoursDeviseDao
import com.example.convertisseurdevise.data.dao.DeviseDao
import com.example.convertisseurdevise.data.model.CoursDevise
import com.example.convertisseurdevise.data.model.Devise
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar

@Database(entities = [Devise::class, CoursDevise::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class DeviseDatabase : RoomDatabase() {
    
    abstract fun deviseDao(): DeviseDao
    abstract fun coursDeviseDao(): CoursDeviseDao
    
    companion object {
        @Volatile
        private var INSTANCE: DeviseDatabase? = null
        
        fun getDatabase(context: Context, scope: CoroutineScope): DeviseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DeviseDatabase::class.java,
                    "devise_database"
                )
                    .addCallback(DeviseDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
    
    private class DeviseDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.deviseDao(), database.coursDeviseDao())
                }
            }
        }
        
        suspend fun populateDatabase(deviseDao: DeviseDao, coursDeviseDao: CoursDeviseDao) {
            deviseDao.deleteAll()
            coursDeviseDao.deleteAll()
            
            val devises = listOf(
                Devise("TND", "Dinar Tunisien", 1, "🇹🇳"),
                Devise("USD", "Dollar Américain", 1, "🇺🇸"),
                Devise("EUR", "Euro", 1, "🇪🇺"),
                Devise("GBP", "Livre Sterling", 1, "🇬🇧"),
                Devise("JPY", "Yen Japonais", 100, "🇯🇵"),
                Devise("CHF", "Franc Suisse", 1, "🇨🇭"),
                Devise("CAD", "Dollar Canadien", 1, "🇨🇦"),
                Devise("AUD", "Dollar Australien", 1, "🇦🇺")
            )
            
            devises.forEach { deviseDao.insert(it) }
            
            val today = Calendar.getInstance().timeInMillis
            val coursDevises = listOf(
                CoursDevise(0, "TND", 1.0, today, 0.0),
                CoursDevise(0, "USD", 3.15, today, 0.0),
                CoursDevise(0, "EUR", 3.45, today, 0.0),
                CoursDevise(0, "GBP", 4.05, today, 0.0),
                CoursDevise(0, "JPY", 2.10, today, 0.0),
                CoursDevise(0, "CHF", 3.75, today, 0.0),
                CoursDevise(0, "CAD", 2.35, today, 0.0),
                CoursDevise(0, "AUD", 2.05, today, 0.0)
            )
            
            coursDevises.forEach { coursDeviseDao.insert(it) }
        }
    }
}

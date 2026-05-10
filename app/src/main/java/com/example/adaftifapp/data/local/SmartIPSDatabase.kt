package com.example.adaftifapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.adaftifapp.data.local.dao.HasilKuisDao
import com.example.adaftifapp.data.local.dao.MateriDao
import com.example.adaftifapp.data.local.dao.SoalDao
import com.example.adaftifapp.data.local.dao.UserDao
import com.example.adaftifapp.data.local.entities.HasilKuisEntity
import com.example.adaftifapp.data.local.entities.MateriEntity
import com.example.adaftifapp.data.local.entities.SoalEntity
import com.example.adaftifapp.data.local.entities.UserEntity

@Database(
    entities = [
        UserEntity::class,
        MateriEntity::class,
        SoalEntity::class,
        HasilKuisEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class SmartIPSDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun materiDao(): MateriDao
    abstract fun soalDao(): SoalDao
    abstract fun hasilKuisDao(): HasilKuisDao

    companion object {
        @Volatile
        private var INSTANCE: SmartIPSDatabase? = null

        fun getDatabase(context: Context): SmartIPSDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SmartIPSDatabase::class.java,
                    "smartips_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


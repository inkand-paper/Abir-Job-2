package com.example.abir_job2.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import com.example.abir_job2.dao.RoomDao
import com.example.abir_job2.model.RoomEntity

@Database(entities = [RoomEntity::class], version = 1)
abstract class RoomDatabase: androidx.room.RoomDatabase() {
    abstract fun roomDao(): RoomDao
    companion object{
        private var INSTANCE: RoomDatabase? = null
        fun getDatabase(context: Context): RoomDatabase{
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(context.applicationContext, RoomDatabase::class.java,"user_db").build()
                INSTANCE = instance
                instance
            }
        }
    }
}
package com.example.virasat.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [HeritageSite::class, User::class], version = 5, exportSchema = false)
abstract class HeritageDatabase : RoomDatabase() {
    abstract fun heritageDao(): HeritageDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: HeritageDatabase? = null

        fun getDatabase(context: Context): HeritageDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HeritageDatabase::class.java,
                    "heritage_database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}

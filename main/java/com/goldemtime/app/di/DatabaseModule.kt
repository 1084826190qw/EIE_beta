package com.goldemtime.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.goldemtime.app.receiver.ActivityDao
import com.goldemtime.app.data.dao.HabitDao
import com.goldemtime.app.data.dao.AppUsageDao
import com.goldemtime.app.receiver.ActivityEntity
import com.goldemtime.app.data.entities.HabitEntity
import com.goldemtime.app.data.entities.AppUsageEntity

@Database(
    entities = [ActivityEntity::class, HabitEntity::class, AppUsageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun activityDao(): ActivityDao
    abstract fun habitDao(): HabitDao
    abstract fun appUsageDao(): AppUsageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "goldemtime_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

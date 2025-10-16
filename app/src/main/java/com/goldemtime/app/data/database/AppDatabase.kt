package com.goldemtime.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.goldemtime.app.data.dao.*
import com.goldemtime.app.data.entities.*

@Database(
    entities = [
        AppUsageEntity::class,
        BlockScheduleEntity::class,
        HabitEntity::class,
        UserEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appUsageDao(): AppUsageDao
    abstract fun blockScheduleDao(): BlockScheduleDao
    abstract fun habitDao(): HabitDao
    abstract fun userDao(): UserDao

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

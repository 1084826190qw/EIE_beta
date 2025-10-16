package com.goldemtime.app.data.dao

import androidx.room.*
import com.goldemtime.app.data.entities.AppUsageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppUsageDao {
    
    @Query("SELECT * FROM app_usage WHERE packageName = :packageName AND date = :date")
    suspend fun getUsageByPackageAndDate(packageName: String, date: String): AppUsageEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsage(usage: AppUsageEntity)
    
    @Update
    suspend fun updateUsage(usage: AppUsageEntity)
    
    @Query("SELECT * FROM app_usage WHERE packageName = :packageName ORDER BY date DESC")
    fun getUsageHistory(packageName: String): Flow<List<AppUsageEntity>>
    
    @Query("SELECT * FROM app_usage WHERE date = :date")
    fun getUsageByDate(date: String): Flow<List<AppUsageEntity>>
    
    @Query("SELECT SUM(accessCount) FROM app_usage WHERE packageName = :packageName")
    suspend fun getTotalAccessCount(packageName: String): Int?
    
    @Query("SELECT * FROM app_usage WHERE packageName = :packageName AND date BETWEEN :startDate AND :endDate")
    fun getUsageInDateRange(packageName: String, startDate: String, endDate: String): Flow<List<AppUsageEntity>>
}

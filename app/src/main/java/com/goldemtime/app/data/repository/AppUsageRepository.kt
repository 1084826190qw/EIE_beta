package com.goldemtime.app.data.repository

import com.goldemtime.app.data.dao.AppUsageDao
import com.goldemtime.app.data.entities.AppUsageEntity
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppUsageRepository @Inject constructor(
    private val appUsageDao: AppUsageDao
) {
    
    fun getUsageHistory(packageName: String): Flow<List<AppUsageEntity>> {
        return appUsageDao.getUsageHistory(packageName)
    }
    
    fun getUsageByDate(date: String): Flow<List<AppUsageEntity>> {
        return appUsageDao.getUsageByDate(date)
    }
    
    suspend fun getTotalAccessCount(packageName: String): Int {
        return appUsageDao.getTotalAccessCount(packageName) ?: 0
    }
    
    suspend fun recordAppAccess(packageName: String, appName: String) {
        val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val currentTime = System.currentTimeMillis()
        
        val existingUsage = appUsageDao.getUsageByPackageAndDate(packageName, currentDate)
        
        if (existingUsage != null) {
            val updatedUsage = existingUsage.copy(
                accessCount = existingUsage.accessCount + 1,
                timestamp = currentTime
            )
            appUsageDao.updateUsage(updatedUsage)
        } else {
            val newUsage = AppUsageEntity(
                packageName = packageName,
                appName = appName,
                timestamp = currentTime,
                date = currentDate,
                accessCount = 1
            )
            appUsageDao.insertUsage(newUsage)
        }
    }
    
    fun getUsageInDateRange(packageName: String, startDate: String, endDate: String): Flow<List<AppUsageEntity>> {
        return appUsageDao.getUsageInDateRange(packageName, startDate, endDate)
    }
}

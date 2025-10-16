package com.goldemtime.app.data.repository

import com.goldemtime.app.data.dao.BlockScheduleDao
import com.goldemtime.app.data.entities.BlockScheduleEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BlockScheduleRepository @Inject constructor(
    private val blockScheduleDao: BlockScheduleDao
) {
    
    suspend fun getScheduleByPackage(packageName: String): BlockScheduleEntity? {
        return blockScheduleDao.getScheduleByPackage(packageName)
    }
    
    suspend fun saveSchedule(schedule: BlockScheduleEntity) {
        blockScheduleDao.insertSchedule(schedule)
    }
    
    suspend fun updateSchedule(schedule: BlockScheduleEntity) {
        blockScheduleDao.updateSchedule(schedule)
    }
    
    suspend fun deleteSchedule(schedule: BlockScheduleEntity) {
        blockScheduleDao.deleteSchedule(schedule)
    }
    
    fun getAllActiveSchedules(): Flow<List<BlockScheduleEntity>> {
        return blockScheduleDao.getAllActiveSchedules()
    }
    
    fun getAllSchedules(): Flow<List<BlockScheduleEntity>> {
        return blockScheduleDao.getAllSchedules()
    }
    
    suspend fun createTikTokSchedule(
        isEnabled: Boolean = true,
        mondayStart: String? = null,
        mondayEnd: String? = null,
        tuesdayStart: String? = null,
        tuesdayEnd: String? = null,
        wednesdayStart: String? = null,
        wednesdayEnd: String? = null,
        thursdayStart: String? = null,
        thursdayEnd: String? = null,
        fridayStart: String? = null,
        fridayEnd: String? = null,
        saturdayStart: String? = null,
        saturdayEnd: String? = null,
        sundayStart: String? = null,
        sundayEnd: String? = null
    ) {
        val schedule = BlockScheduleEntity(
            packageName = "com.zhiliaoapp.musically", // TikTok package name
            isEnabled = isEnabled,
            mondayStart = mondayStart,
            mondayEnd = mondayEnd,
            tuesdayStart = tuesdayStart,
            tuesdayEnd = tuesdayEnd,
            wednesdayStart = wednesdayStart,
            wednesdayEnd = wednesdayEnd,
            thursdayStart = thursdayStart,
            thursdayEnd = thursdayEnd,
            fridayStart = fridayStart,
            fridayEnd = fridayEnd,
            saturdayStart = saturdayStart,
            saturdayEnd = saturdayEnd,
            sundayStart = sundayStart,
            sundayEnd = sundayEnd
        )
        saveSchedule(schedule)
    }
}

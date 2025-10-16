package com.goldemtime.app.data.dao

import androidx.room.*
import com.goldemtime.app.data.entities.BlockScheduleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BlockScheduleDao {
    
    @Query("SELECT * FROM block_schedule WHERE packageName = :packageName")
    suspend fun getScheduleByPackage(packageName: String): BlockScheduleEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedule(schedule: BlockScheduleEntity)
    
    @Update
    suspend fun updateSchedule(schedule: BlockScheduleEntity)
    
    @Delete
    suspend fun deleteSchedule(schedule: BlockScheduleEntity)
    
    @Query("SELECT * FROM block_schedule WHERE isEnabled = 1")
    fun getAllActiveSchedules(): Flow<List<BlockScheduleEntity>>
    
    @Query("SELECT * FROM block_schedule")
    fun getAllSchedules(): Flow<List<BlockScheduleEntity>>
}

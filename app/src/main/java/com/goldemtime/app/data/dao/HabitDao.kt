package com.goldemtime.app.data.dao

import androidx.room.*
import com.goldemtime.app.data.entities.HabitEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    
    @Query("SELECT * FROM habits WHERE dayOfWeek = :dayOfWeek")
    fun getHabitsByDay(dayOfWeek: Int): Flow<List<HabitEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: HabitEntity)
    
    @Update
    suspend fun updateHabit(habit: HabitEntity)
    
    @Delete
    suspend fun deleteHabit(habit: HabitEntity)
    
    @Query("SELECT * FROM habits")
    fun getAllHabits(): Flow<List<HabitEntity>>
    
    @Query("SELECT * FROM habits WHERE category = :category")
    fun getHabitsByCategory(category: String): Flow<List<HabitEntity>>
    
    @Query("SELECT * FROM habits WHERE isCompleted = 1 AND completedDate = :date")
    fun getCompletedHabitsByDate(date: String): Flow<List<HabitEntity>>
}

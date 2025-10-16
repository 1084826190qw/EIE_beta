package com.goldemtime.app.data.supabase

import com.goldemtime.app.data.supabase.models.*
import com.goldemtime.app.data.supabase.repository.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CompleteSupabaseService @Inject constructor(
    private val userRepository: SimpleSupabaseUserRepository,
    private val habitRepository: SimpleSupabaseHabitRepository,
    private val appUsageRepository: SimpleSupabaseAppUsageRepository,
    private val blockScheduleRepository: SimpleSupabaseBlockScheduleRepository
) {
    
    // User operations
    suspend fun createUser(name: String, email: String): Result<User> {
        val user = User(
            name = name,
            email = email,
            is_active = true
        )
        return userRepository.createUser(user)
    }
    
    suspend fun getAllUsers(): Result<List<User>> = userRepository.getAllUsers()
    fun getAllUsersFlow(): Flow<Result<List<User>>> = userRepository.getAllUsersFlow()
    
    // Habit operations
    suspend fun createHabit(title: String, description: String, category: String, dayOfWeek: Int, userId: Long? = null): Result<Habit> {
        val habit = Habit(
            title = title,
            description = description,
            category = category,
            day_of_week = dayOfWeek,
            user_id = userId
        )
        return habitRepository.createHabit(habit)
    }
    
    suspend fun getAllHabits(): Result<List<Habit>> = habitRepository.getAllHabits()
    fun getAllHabitsFlow(): Flow<Result<List<Habit>>> = habitRepository.getAllHabitsFlow()
    
    // App Usage operations
    suspend fun createAppUsage(packageName: String, appName: String, userId: Long? = null): Result<AppUsage> {
        val appUsage = AppUsage(
            package_name = packageName,
            app_name = appName,
            timestamp = System.currentTimeMillis(),
            date = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date()),
            user_id = userId
        )
        return appUsageRepository.createAppUsage(appUsage)
    }
    
    suspend fun getAllAppUsage(): Result<List<AppUsage>> = appUsageRepository.getAllAppUsage()
    fun getAllAppUsageFlow(): Flow<Result<List<AppUsage>>> = appUsageRepository.getAllAppUsageFlow()
    
    // Block Schedule operations
    suspend fun createBlockSchedule(packageName: String, userId: Long? = null): Result<BlockSchedule> {
        val blockSchedule = BlockSchedule(
            package_name = packageName,
            user_id = userId
        )
        return blockScheduleRepository.createBlockSchedule(blockSchedule)
    }
    
    suspend fun getAllBlockSchedules(): Result<List<BlockSchedule>> = blockScheduleRepository.getAllBlockSchedules()
    fun getAllBlockSchedulesFlow(): Flow<Result<List<BlockSchedule>>> = blockScheduleRepository.getAllBlockSchedulesFlow()
    
    // Test all connections
    suspend fun testAllConnections(): Result<Map<String, Boolean>> {
        return try {
            val results = mapOf<String, Boolean>(
                "users" to (userRepository.testConnection().getOrNull() ?: false),
                "habits" to (habitRepository.testConnection().getOrNull() ?: false),
                "app_usage" to (appUsageRepository.testConnection().getOrNull() ?: false),
                "block_schedule" to (blockScheduleRepository.testConnection().getOrNull() ?: false)
            )
            Result.success(results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

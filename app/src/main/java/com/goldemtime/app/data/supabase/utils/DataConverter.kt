package com.goldemtime.app.data.supabase.utils

import com.goldemtime.app.data.entities.*
import com.goldemtime.app.data.supabase.models.*
import java.text.SimpleDateFormat
import java.util.*

object DataConverter {
    
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val isoDateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
    
    // User conversions
    fun UserEntity.toSupabaseUser(): User {
        return User(
            id = if (id == 0L) null else id,
            name = name,
            email = email,
            age = age,
            goals = goals,
            created_at = isoDateFormat.format(Date(createdAt)),
            is_active = isActive
        )
    }
    
    fun User.toUserEntity(): UserEntity {
        return UserEntity(
            id = id ?: 0L,
            name = name,
            email = email,
            age = age,
            goals = goals,
            createdAt = created_at?.let { isoDateFormat.parse(it)?.time } ?: System.currentTimeMillis(),
            isActive = is_active
        )
    }
    
    // Habit conversions
    fun HabitEntity.toSupabaseHabit(userId: Long? = null): Habit {
        return Habit(
            id = if (id == 0L) null else id,
            title = title,
            description = description,
            category = category,
            day_of_week = dayOfWeek,
            is_completed = isCompleted,
            completed_date = completedDate,
            user_id = userId
        )
    }
    
    fun Habit.toHabitEntity(): HabitEntity {
        return HabitEntity(
            id = id ?: 0L,
            title = title,
            description = description,
            category = category,
            dayOfWeek = day_of_week,
            isCompleted = is_completed,
            completedDate = completed_date
        )
    }
    
    // AppUsage conversions
    fun AppUsageEntity.toSupabaseAppUsage(userId: Long? = null): AppUsage {
        return AppUsage(
            id = if (id == 0L) null else id,
            package_name = packageName,
            app_name = appName,
            timestamp = timestamp,
            date = date,
            access_count = accessCount,
            user_id = userId
        )
    }
    
    fun AppUsage.toAppUsageEntity(): AppUsageEntity {
        return AppUsageEntity(
            id = id ?: 0L,
            packageName = package_name,
            appName = app_name,
            timestamp = timestamp,
            date = date,
            accessCount = access_count
        )
    }
    
    // BlockSchedule conversions
    fun BlockScheduleEntity.toSupabaseBlockSchedule(userId: Long? = null): BlockSchedule {
        return BlockSchedule(
            id = if (id == 0L) null else id,
            package_name = packageName,
            is_enabled = isEnabled,
            monday_start = mondayStart,
            monday_end = mondayEnd,
            tuesday_start = tuesdayStart,
            tuesday_end = tuesdayEnd,
            wednesday_start = wednesdayStart,
            wednesday_end = wednesdayEnd,
            thursday_start = thursdayStart,
            thursday_end = thursdayEnd,
            friday_start = fridayStart,
            friday_end = fridayEnd,
            saturday_start = saturdayStart,
            saturday_end = saturdayEnd,
            sunday_start = sundayStart,
            sunday_end = sundayEnd,
            user_id = userId
        )
    }
    
    fun BlockSchedule.toBlockScheduleEntity(): BlockScheduleEntity {
        return BlockScheduleEntity(
            id = id ?: 0L,
            packageName = package_name,
            isEnabled = is_enabled,
            mondayStart = monday_start,
            mondayEnd = monday_end,
            tuesdayStart = tuesday_start,
            tuesdayEnd = tuesday_end,
            wednesdayStart = wednesday_start,
            wednesdayEnd = wednesday_end,
            thursdayStart = thursday_start,
            thursdayEnd = thursday_end,
            fridayStart = friday_start,
            fridayEnd = friday_end,
            saturdayStart = saturday_start,
            saturdayEnd = saturday_end,
            sundayStart = sunday_start,
            sundayEnd = sunday_end
        )
    }
}

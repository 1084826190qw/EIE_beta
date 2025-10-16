package com.goldemtime.app.data.supabase.repository

import com.goldemtime.app.data.supabase.SupabaseClient
import com.goldemtime.app.data.supabase.models.Habit
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SimpleSupabaseHabitRepository @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    
    suspend fun createHabit(habit: Habit): Result<Habit> {
        return try {
            val result = supabaseClient.client.from("habits").insert(habit).decodeSingle<Habit>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllHabits(): Result<List<Habit>> {
        return try {
            val result = supabaseClient.client.from("habits")
                .select()
                .decodeList<Habit>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getAllHabitsFlow(): Flow<Result<List<Habit>>> = flow {
        try {
            val result = supabaseClient.client.from("habits")
                .select()
                .decodeList<Habit>()
            emit(Result.success(result))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun testConnection(): Result<Boolean> {
        return try {
            supabaseClient.client.from("habits").select()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

package com.goldemtime.app.data.supabase.repository

import com.goldemtime.app.data.supabase.SupabaseClient
import com.goldemtime.app.data.supabase.models.BlockSchedule
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SimpleSupabaseBlockScheduleRepository @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    
    suspend fun createBlockSchedule(blockSchedule: BlockSchedule): Result<BlockSchedule> {
        return try {
            val result = supabaseClient.client.from("block_schedule").insert(blockSchedule).decodeSingle<BlockSchedule>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllBlockSchedules(): Result<List<BlockSchedule>> {
        return try {
            val result = supabaseClient.client.from("block_schedule")
                .select()
                .decodeList<BlockSchedule>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getAllBlockSchedulesFlow(): Flow<Result<List<BlockSchedule>>> = flow {
        try {
            val result = supabaseClient.client.from("block_schedule")
                .select()
                .decodeList<BlockSchedule>()
            emit(Result.success(result))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun testConnection(): Result<Boolean> {
        return try {
            supabaseClient.client.from("block_schedule").select()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

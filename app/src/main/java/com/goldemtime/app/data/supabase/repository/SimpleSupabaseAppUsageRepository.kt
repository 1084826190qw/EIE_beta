package com.goldemtime.app.data.supabase.repository

import com.goldemtime.app.data.supabase.SupabaseClient
import com.goldemtime.app.data.supabase.models.AppUsage
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SimpleSupabaseAppUsageRepository @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    
    suspend fun createAppUsage(appUsage: AppUsage): Result<AppUsage> {
        return try {
            val result = supabaseClient.client.from("app_usage").insert(appUsage).decodeSingle<AppUsage>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllAppUsage(): Result<List<AppUsage>> {
        return try {
            val result = supabaseClient.client.from("app_usage")
                .select()
                .decodeList<AppUsage>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getAllAppUsageFlow(): Flow<Result<List<AppUsage>>> = flow {
        try {
            val result = supabaseClient.client.from("app_usage")
                .select()
                .decodeList<AppUsage>()
            emit(Result.success(result))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun testConnection(): Result<Boolean> {
        return try {
            supabaseClient.client.from("app_usage").select()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

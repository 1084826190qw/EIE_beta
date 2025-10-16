package com.goldemtime.app.data.supabase.repository

import com.goldemtime.app.data.supabase.SupabaseClient
import com.goldemtime.app.data.supabase.models.User
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SimpleSupabaseUserRepository @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    
    suspend fun createUser(user: User): Result<User> {
        return try {
            val result = supabaseClient.client.from("users").insert(user).decodeSingle<User>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllUsers(): Result<List<User>> {
        return try {
            val result = supabaseClient.client.from("users")
                .select()
                .decodeList<User>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getAllUsersFlow(): Flow<Result<List<User>>> = flow {
        try {
            val result = supabaseClient.client.from("users")
                .select()
                .decodeList<User>()
            emit(Result.success(result))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun testConnection(): Result<Boolean> {
        return try {
            supabaseClient.client.from("users").select()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

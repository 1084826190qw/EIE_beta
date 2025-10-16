package com.goldemtime.app.data.supabase

import com.goldemtime.app.data.supabase.models.User
import com.goldemtime.app.data.supabase.repository.SimpleSupabaseUserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseService @Inject constructor(
    private val supabaseClient: SupabaseClient,
    private val userRepository: SimpleSupabaseUserRepository
) {
    
    // Example: Create a new user
    suspend fun createUser(name: String, email: String): Result<User> {
        val user = User(
            name = name,
            email = email,
            is_active = true
        )
        return userRepository.createUser(user)
    }
    
    // Example: Get all users
    suspend fun getAllUsers(): Result<List<User>> {
        return userRepository.getAllUsers()
    }
    
    // Example: Get all users as Flow
    fun getAllUsersFlow(): Flow<Result<List<User>>> {
        return userRepository.getAllUsersFlow()
    }
    
    // Example: Test connection
    suspend fun testConnection(): Result<Boolean> {
        return userRepository.testConnection()
    }
}

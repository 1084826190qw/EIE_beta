package com.goldemtime.app.data.repository

import com.goldemtime.app.data.dao.UserDao
import com.goldemtime.app.data.entities.UserEntity
import com.goldemtime.app.data.supabase.repository.SimpleSupabaseUserRepository
import com.goldemtime.app.data.supabase.utils.DataConverter.toSupabaseUser
import com.goldemtime.app.data.supabase.utils.DataConverter.toUserEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val supabaseUserRepository: SimpleSupabaseUserRepository
) {
    
    // Local operations
    suspend fun insertUserLocal(user: UserEntity) = userDao.insertUser(user)
    
    suspend fun updateUserLocal(user: UserEntity) = userDao.updateUser(user)
    
    fun getAllUsersLocal(): Flow<List<UserEntity>> = userDao.getAllUsers()
    
    suspend fun getActiveUserLocal(): UserEntity? = userDao.getActiveUser()
    
    fun getActiveUserFlowLocal(): Flow<UserEntity?> = userDao.getActiveUserFlow()
    
    // Remote operations
    suspend fun createUserRemote(user: UserEntity): Result<UserEntity> {
        return try {
            val supabaseUser = user.toSupabaseUser()
            val result = supabaseUserRepository.createUser(supabaseUser)
            result.map { it.toUserEntity() }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllUsersRemote(): Result<List<UserEntity>> {
        return try {
            val result = supabaseUserRepository.getAllUsers()
            result.map { users -> users.map { it.toUserEntity() } }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getAllUsersRemoteFlow(): Flow<Result<List<UserEntity>>> {
        return supabaseUserRepository.getAllUsersFlow().map { result ->
            result.map { users -> users.map { it.toUserEntity() } }
        }
    }
    
    suspend fun testConnectionRemote(): Result<Boolean> {
        return supabaseUserRepository.testConnection()
    }
    
    // Sync operations
    suspend fun syncUserToRemote(user: UserEntity): Result<UserEntity> {
        return createUserRemote(user)
    }
    
    suspend fun syncAllUsersFromRemote(): Result<List<UserEntity>> {
        return try {
            val remoteResult = getAllUsersRemote()
            if (remoteResult.isSuccess) {
                val users = remoteResult.getOrNull() ?: emptyList()
                // Update local database with remote users
                users.forEach { user ->
                    insertUserLocal(user)
                }
                Result.success(users)
            } else {
                remoteResult
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
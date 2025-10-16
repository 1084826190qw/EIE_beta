package com.goldemtime.app.data.dao

import androidx.room.*
import com.goldemtime.app.data.entities.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    
    @Query("SELECT * FROM users WHERE isActive = 1 LIMIT 1")
    suspend fun getActiveUser(): UserEntity?
    
    @Query("SELECT * FROM users WHERE isActive = 1 LIMIT 1")
    fun getActiveUserFlow(): Flow<UserEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)
    
    @Update
    suspend fun updateUser(user: UserEntity)
    
    @Query("UPDATE users SET isActive = 0 WHERE id != :userId")
    suspend fun deactivateOtherUsers(userId: Long)
    
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<UserEntity>>
}

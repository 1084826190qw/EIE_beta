package com.goldemtime.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val email: String,
    val age: Int? = null,
    val goals: String? = null, // JSON string with user goals
    val createdAt: Long = System.currentTimeMillis(),
    val isActive: Boolean = true
)

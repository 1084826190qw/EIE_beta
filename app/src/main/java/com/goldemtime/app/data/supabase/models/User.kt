package com.goldemtime.app.data.supabase.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Long? = null,
    val name: String,
    val email: String,
    val age: Int? = null,
    val goals: String? = null, // JSON string with user goals
    val created_at: String? = null, // ISO 8601 format
    val is_active: Boolean = true
)

package com.goldemtime.app.data.supabase.models

import kotlinx.serialization.Serializable

@Serializable
data class AppUsage(
    val id: Long? = null,
    val package_name: String,
    val app_name: String,
    val timestamp: Long,
    val date: String, // YYYY-MM-DD format
    val access_count: Int = 1,
    val user_id: Long? = null // Foreign key to users table
)

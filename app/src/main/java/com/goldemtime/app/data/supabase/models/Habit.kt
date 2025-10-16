package com.goldemtime.app.data.supabase.models

import kotlinx.serialization.Serializable

@Serializable
data class Habit(
    val id: Long? = null,
    val title: String,
    val description: String,
    val category: String, // "exercise", "wellness", "recreation"
    val day_of_week: Int, // 1-7 (Monday-Sunday)
    val is_completed: Boolean = false,
    val completed_date: String? = null, // YYYY-MM-DD format
    val user_id: Long? = null // Foreign key to users table
)

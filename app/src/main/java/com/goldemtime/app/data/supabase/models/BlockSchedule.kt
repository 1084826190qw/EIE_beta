package com.goldemtime.app.data.supabase.models

import kotlinx.serialization.Serializable

@Serializable
data class BlockSchedule(
    val id: Long? = null,
    val package_name: String,
    val is_enabled: Boolean = true,
    val monday_start: String? = null, // HH:mm format
    val monday_end: String? = null,
    val tuesday_start: String? = null,
    val tuesday_end: String? = null,
    val wednesday_start: String? = null,
    val wednesday_end: String? = null,
    val thursday_start: String? = null,
    val thursday_end: String? = null,
    val friday_start: String? = null,
    val friday_end: String? = null,
    val saturday_start: String? = null,
    val saturday_end: String? = null,
    val sunday_start: String? = null,
    val sunday_end: String? = null,
    val user_id: Long? = null // Foreign key to users table
)

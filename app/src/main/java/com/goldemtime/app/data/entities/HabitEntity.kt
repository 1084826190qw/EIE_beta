package com.goldemtime.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val category: String, // "exercise", "wellness", "recreation"
    val dayOfWeek: Int, // 1-7 (Monday-Sunday)
    val isCompleted: Boolean = false,
    val completedDate: String? = null // YYYY-MM-DD format
)

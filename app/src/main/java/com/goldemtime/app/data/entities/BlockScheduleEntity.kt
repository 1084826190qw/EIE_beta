package com.goldemtime.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "block_schedule")
data class BlockScheduleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val packageName: String,
    val isEnabled: Boolean = true,
    val mondayStart: String? = null, // HH:mm format
    val mondayEnd: String? = null,
    val tuesdayStart: String? = null,
    val tuesdayEnd: String? = null,
    val wednesdayStart: String? = null,
    val wednesdayEnd: String? = null,
    val thursdayStart: String? = null,
    val thursdayEnd: String? = null,
    val fridayStart: String? = null,
    val fridayEnd: String? = null,
    val saturdayStart: String? = null,
    val saturdayEnd: String? = null,
    val sundayStart: String? = null,
    val sundayEnd: String? = null
)

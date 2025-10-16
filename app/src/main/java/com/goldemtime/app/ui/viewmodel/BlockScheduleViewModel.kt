package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.entities.BlockScheduleEntity
import com.goldemtime.app.data.repository.BlockScheduleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class BlockScheduleUiState(
    val isBlockingEnabled: Boolean = false,
    val isCurrentlyBlocked: Boolean = false,
    val mondayStart: String? = null,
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
    val sundayEnd: String? = null,
    val isLoading: Boolean = true
) {
    fun getStartTime(dayKey: String): String? {
        return when (dayKey) {
            "monday" -> mondayStart
            "tuesday" -> tuesdayStart
            "wednesday" -> wednesdayStart
            "thursday" -> thursdayStart
            "friday" -> fridayStart
            "saturday" -> saturdayStart
            "sunday" -> sundayStart
            else -> null
        }
    }
    
    fun getEndTime(dayKey: String): String? {
        return when (dayKey) {
            "monday" -> mondayEnd
            "tuesday" -> tuesdayEnd
            "wednesday" -> wednesdayEnd
            "thursday" -> thursdayEnd
            "friday" -> fridayEnd
            "saturday" -> saturdayEnd
            "sunday" -> sundayEnd
            else -> null
        }
    }
}

@HiltViewModel
class BlockScheduleViewModel @Inject constructor(
    private val blockScheduleRepository: BlockScheduleRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(BlockScheduleUiState())
    val uiState: StateFlow<BlockScheduleUiState> = _uiState.asStateFlow()
    
    init {
        observeSchedule()
    }
    
    private fun observeSchedule() {
        viewModelScope.launch {
            blockScheduleRepository.getAllActiveSchedules().collect { schedules ->
                val tikTokSchedule = schedules.find { it.packageName == "com.zhiliaoapp.musically" }
                
                if (tikTokSchedule != null) {
                    val isCurrentlyBlocked = checkIfCurrentlyBlocked(tikTokSchedule)
                    
                    _uiState.value = _uiState.value.copy(
                        isBlockingEnabled = tikTokSchedule.isEnabled,
                        isCurrentlyBlocked = isCurrentlyBlocked,
                        mondayStart = tikTokSchedule.mondayStart,
                        mondayEnd = tikTokSchedule.mondayEnd,
                        tuesdayStart = tikTokSchedule.tuesdayStart,
                        tuesdayEnd = tikTokSchedule.tuesdayEnd,
                        wednesdayStart = tikTokSchedule.wednesdayStart,
                        wednesdayEnd = tikTokSchedule.wednesdayEnd,
                        thursdayStart = tikTokSchedule.thursdayStart,
                        thursdayEnd = tikTokSchedule.thursdayEnd,
                        fridayStart = tikTokSchedule.fridayStart,
                        fridayEnd = tikTokSchedule.fridayEnd,
                        saturdayStart = tikTokSchedule.saturdayStart,
                        saturdayEnd = tikTokSchedule.saturdayEnd,
                        sundayStart = tikTokSchedule.sundayStart,
                        sundayEnd = tikTokSchedule.sundayEnd,
                        isLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isBlockingEnabled = false,
                        isCurrentlyBlocked = false,
                        isLoading = false
                    )
                }
            }
        }
    }
    
    private fun checkIfCurrentlyBlocked(schedule: BlockScheduleEntity): Boolean {
        if (!schedule.isEnabled) return false
        
        val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val calendar = Calendar.getInstance()
        val currentDay = calendar.get(Calendar.DAY_OF_WEEK)
        
        return when (currentDay) {
            Calendar.MONDAY -> isTimeInRange(currentTime, schedule.mondayStart, schedule.mondayEnd)
            Calendar.TUESDAY -> isTimeInRange(currentTime, schedule.tuesdayStart, schedule.tuesdayEnd)
            Calendar.WEDNESDAY -> isTimeInRange(currentTime, schedule.wednesdayStart, schedule.wednesdayEnd)
            Calendar.THURSDAY -> isTimeInRange(currentTime, schedule.thursdayStart, schedule.thursdayEnd)
            Calendar.FRIDAY -> isTimeInRange(currentTime, schedule.fridayStart, schedule.fridayEnd)
            Calendar.SATURDAY -> isTimeInRange(currentTime, schedule.saturdayStart, schedule.saturdayEnd)
            Calendar.SUNDAY -> isTimeInRange(currentTime, schedule.sundayStart, schedule.sundayEnd)
            else -> false
        }
    }
    
    private fun isTimeInRange(currentTime: String, startTime: String?, endTime: String?): Boolean {
        if (startTime == null || endTime == null) return false
        
        return try {
            val current = SimpleDateFormat("HH:mm", Locale.getDefault()).parse(currentTime)
            val start = SimpleDateFormat("HH:mm", Locale.getDefault()).parse(startTime)
            val end = SimpleDateFormat("HH:mm", Locale.getDefault()).parse(endTime)
            
            current?.let { c ->
                start?.let { s ->
                    end?.let { e ->
                        c >= s && c <= e
                    }
                }
            } ?: false
        } catch (e: Exception) {
            false
        }
    }
    
    fun loadSchedule() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // Data will be loaded through the flow in observeSchedule()
        }
    }
    
    fun toggleBlocking() {
        viewModelScope.launch {
            val currentState = _uiState.value
            val newEnabledState = !currentState.isBlockingEnabled
            
            _uiState.value = currentState.copy(isBlockingEnabled = newEnabledState)
            
            if (newEnabledState) {
                // Create default schedule if none exists
                blockScheduleRepository.createTikTokSchedule(
                    isEnabled = true,
                    mondayStart = currentState.mondayStart ?: "09:00",
                    mondayEnd = currentState.mondayEnd ?: "17:00",
                    tuesdayStart = currentState.tuesdayStart ?: "09:00",
                    tuesdayEnd = currentState.tuesdayEnd ?: "17:00",
                    wednesdayStart = currentState.wednesdayStart ?: "09:00",
                    wednesdayEnd = currentState.wednesdayEnd ?: "17:00",
                    thursdayStart = currentState.thursdayStart ?: "09:00",
                    thursdayEnd = currentState.thursdayEnd ?: "17:00",
                    fridayStart = currentState.fridayStart ?: "09:00",
                    fridayEnd = currentState.fridayEnd ?: "17:00",
                    saturdayStart = currentState.saturdayStart,
                    saturdayEnd = currentState.saturdayEnd,
                    sundayStart = currentState.sundayStart,
                    sundayEnd = currentState.sundayEnd
                )
            } else {
                // Disable existing schedule
                val existingSchedule = blockScheduleRepository.getScheduleByPackage("com.zhiliaoapp.musically")
                existingSchedule?.let { schedule ->
                    val updatedSchedule = schedule.copy(isEnabled = false)
                    blockScheduleRepository.updateSchedule(updatedSchedule)
                }
            }
        }
    }
    
    fun updateStartTime(dayKey: String, time: String) {
        _uiState.value = when (dayKey) {
            "monday" -> _uiState.value.copy(mondayStart = time)
            "tuesday" -> _uiState.value.copy(tuesdayStart = time)
            "wednesday" -> _uiState.value.copy(wednesdayStart = time)
            "thursday" -> _uiState.value.copy(thursdayStart = time)
            "friday" -> _uiState.value.copy(fridayStart = time)
            "saturday" -> _uiState.value.copy(saturdayStart = time)
            "sunday" -> _uiState.value.copy(sundayStart = time)
            else -> _uiState.value
        }
    }
    
    fun updateEndTime(dayKey: String, time: String) {
        _uiState.value = when (dayKey) {
            "monday" -> _uiState.value.copy(mondayEnd = time)
            "tuesday" -> _uiState.value.copy(tuesdayEnd = time)
            "wednesday" -> _uiState.value.copy(wednesdayEnd = time)
            "thursday" -> _uiState.value.copy(thursdayEnd = time)
            "friday" -> _uiState.value.copy(fridayEnd = time)
            "saturday" -> _uiState.value.copy(saturdayEnd = time)
            "sunday" -> _uiState.value.copy(sundayEnd = time)
            else -> _uiState.value
        }
    }
    
    fun saveSchedule() {
        viewModelScope.launch {
            val currentState = _uiState.value
            
            blockScheduleRepository.createTikTokSchedule(
                isEnabled = currentState.isBlockingEnabled,
                mondayStart = currentState.mondayStart,
                mondayEnd = currentState.mondayEnd,
                tuesdayStart = currentState.tuesdayStart,
                tuesdayEnd = currentState.tuesdayEnd,
                wednesdayStart = currentState.wednesdayStart,
                wednesdayEnd = currentState.wednesdayEnd,
                thursdayStart = currentState.thursdayStart,
                thursdayEnd = currentState.thursdayEnd,
                fridayStart = currentState.fridayStart,
                fridayEnd = currentState.fridayEnd,
                saturdayStart = currentState.saturdayStart,
                saturdayEnd = currentState.saturdayEnd,
                sundayStart = currentState.sundayStart,
                sundayEnd = currentState.sundayEnd
            )
        }
    }
}

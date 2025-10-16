package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.entities.HabitEntity
import com.goldemtime.app.data.repository.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class HomeUiState(
    val tikTokAccessCount: Int = 0,
    val completedHabitsToday: Int = 0,
    val isTikTokBlocked: Boolean = false,
    val todayHabits: List<HabitEntity> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val appUsageRepository: AppUsageRepository,
    private val blockScheduleRepository: BlockScheduleRepository,
    private val habitRepository: HabitRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        observeData()
    }
    
    private fun observeData() {
        viewModelScope.launch {
            combine(
                appUsageRepository.getUsageHistory("com.zhiliaoapp.musically"),
                habitRepository.getAllHabits(),
                blockScheduleRepository.getAllActiveSchedules()
            ) { usageHistory, allHabits, activeSchedules ->
                val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                val calendar = Calendar.getInstance()
                val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) // 1=Sunday, 2=Monday, etc.
                val adjustedDayOfWeek = if (dayOfWeek == 1) 7 else dayOfWeek - 1 // Convert to 1=Monday, 7=Sunday
                
                val todayHabits = allHabits.filter { it.dayOfWeek == adjustedDayOfWeek }
                val completedHabitsToday = todayHabits.count { it.isCompleted }
                val totalAccessCount = appUsageRepository.getTotalAccessCount("com.zhiliaoapp.musically")
                
                // Check if TikTok is currently blocked
                val tikTokSchedule = activeSchedules.find { it.packageName == "com.zhiliaoapp.musically" }
                val isCurrentlyBlocked = tikTokSchedule?.let { schedule ->
                    if (!schedule.isEnabled) return@let false
                    
                    val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                    val currentDay = calendar.get(Calendar.DAY_OF_WEEK)
                    
                    when (currentDay) {
                        Calendar.MONDAY -> isTimeInRange(currentTime, schedule.mondayStart, schedule.mondayEnd)
                        Calendar.TUESDAY -> isTimeInRange(currentTime, schedule.tuesdayStart, schedule.tuesdayEnd)
                        Calendar.WEDNESDAY -> isTimeInRange(currentTime, schedule.wednesdayStart, schedule.wednesdayEnd)
                        Calendar.THURSDAY -> isTimeInRange(currentTime, schedule.thursdayStart, schedule.thursdayEnd)
                        Calendar.FRIDAY -> isTimeInRange(currentTime, schedule.fridayStart, schedule.fridayEnd)
                        Calendar.SATURDAY -> isTimeInRange(currentTime, schedule.saturdayStart, schedule.saturdayEnd)
                        Calendar.SUNDAY -> isTimeInRange(currentTime, schedule.sundayStart, schedule.sundayEnd)
                        else -> false
                    }
                } ?: false
                
                _uiState.value = _uiState.value.copy(
                    tikTokAccessCount = totalAccessCount,
                    completedHabitsToday = completedHabitsToday,
                    isTikTokBlocked = isCurrentlyBlocked,
                    todayHabits = todayHabits,
                    isLoading = false
                )
            }.collect()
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
    
    fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // Data will be loaded through the combine flow in observeData()
        }
    }
    
    fun toggleHabitComplete(habitId: Long) {
        viewModelScope.launch {
            // This is a simplified implementation
            // In a real app, you'd want to get the specific habit and update it
            val currentHabits = _uiState.value.todayHabits
            val habit = currentHabits.find { it.id == habitId }
            habit?.let {
                val updatedHabit = it.copy(
                    isCompleted = !it.isCompleted,
                    completedDate = if (!it.isCompleted) {
                        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                    } else null
                )
                habitRepository.updateHabit(updatedHabit)
            }
        }
    }
}

package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.entities.AppUsageEntity
import com.goldemtime.app.data.repository.AppUsageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class UsageStatsUiState(
    val totalAccessCount: Int = 0,
    val todayAccessCount: Int = 0,
    val daysWithUsage: Int = 0,
    val lastAccessTime: String? = null,
    val usageHistory: List<AppUsageEntity> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class UsageStatsViewModel @Inject constructor(
    private val appUsageRepository: AppUsageRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(UsageStatsUiState())
    val uiState: StateFlow<UsageStatsUiState> = _uiState.asStateFlow()
    
    init {
        observeUsageData()
    }
    
    private fun observeUsageData() {
        viewModelScope.launch {
            appUsageRepository.getUsageHistory("com.zhiliaoapp.musically").collect { usageHistory ->
                val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                
                val totalAccessCount = usageHistory.sumOf { it.accessCount }
                val todayUsage = usageHistory.find { it.date == currentDate }
                val todayAccessCount = todayUsage?.accessCount ?: 0
                val daysWithUsage = usageHistory.size
                val lastAccessTime = usageHistory.maxByOrNull { it.timestamp }?.let { usage ->
                    SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(usage.timestamp))
                }
                
                _uiState.value = _uiState.value.copy(
                    totalAccessCount = totalAccessCount,
                    todayAccessCount = todayAccessCount,
                    daysWithUsage = daysWithUsage,
                    lastAccessTime = lastAccessTime,
                    usageHistory = usageHistory.take(20), // Show last 20 entries
                    isLoading = false
                )
            }
        }
    }
    
    fun loadStats() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // Data will be loaded through the flow in observeUsageData()
        }
    }
}

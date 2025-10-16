package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.supabase.CompleteSupabaseService
import com.goldemtime.app.data.supabase.models.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CompleteSupabaseTestUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val habits: List<Habit> = emptyList(),
    val appUsage: List<AppUsage> = emptyList(),
    val blockSchedules: List<BlockSchedule> = emptyList(),
    val error: String? = null,
    val connectionResults: Map<String, Boolean>? = null
)

@HiltViewModel
class CompleteSupabaseTestViewModel @Inject constructor(
    private val supabaseService: CompleteSupabaseService
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CompleteSupabaseTestUiState())
    val uiState: StateFlow<CompleteSupabaseTestUiState> = _uiState.asStateFlow()
    
    fun testAllConnections() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.testAllConnections()
                if (result.isSuccess) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        connectionResults = result.getOrNull(),
                        error = null
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.exceptionOrNull()?.message
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun createSampleUser() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.createUser("Test User", "test@example.com")
                if (result.isSuccess) {
                    loadAllData()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.exceptionOrNull()?.message
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun createSampleHabit() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.createHabit(
                    title = "Test Habit",
                    description = "This is a test habit",
                    category = "exercise",
                    dayOfWeek = 1
                )
                if (result.isSuccess) {
                    loadAllData()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.exceptionOrNull()?.message
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun createSampleAppUsage() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.createAppUsage(
                    packageName = "com.example.app",
                    appName = "Test App"
                )
                if (result.isSuccess) {
                    loadAllData()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.exceptionOrNull()?.message
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun createSampleBlockSchedule() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.createBlockSchedule(
                    packageName = "com.example.blockedapp"
                )
                if (result.isSuccess) {
                    loadAllData()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.exceptionOrNull()?.message
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun loadAllData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val usersResult = supabaseService.getAllUsers()
                val habitsResult = supabaseService.getAllHabits()
                val appUsageResult = supabaseService.getAllAppUsage()
                val blockSchedulesResult = supabaseService.getAllBlockSchedules()
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    users = usersResult.getOrNull() ?: emptyList(),
                    habits = habitsResult.getOrNull() ?: emptyList(),
                    appUsage = appUsageResult.getOrNull() ?: emptyList(),
                    blockSchedules = blockSchedulesResult.getOrNull() ?: emptyList(),
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
}

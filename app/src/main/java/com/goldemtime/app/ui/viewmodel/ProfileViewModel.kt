package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.entities.UserEntity
import com.goldemtime.app.data.repository.HabitRepository
import com.goldemtime.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class ProfileUiState(
    val user: UserEntity? = null,
    val daysUsingApp: Int = 0,
    val totalCompletedHabits: Int = 0,
    val isLoading: Boolean = true
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val habitRepository: HabitRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    init {
        observeUserData()
    }
    
    private fun observeUserData() {
        viewModelScope.launch {
            combine(
                userRepository.getActiveUserFlowLocal(),
                habitRepository.getAllHabits()
            ) { user: UserEntity?, allHabits: List<com.goldemtime.app.data.entities.HabitEntity> ->
                val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                val completedHabits = allHabits.count { it.isCompleted }
                
                // Calculate days using app (simplified - in real app you'd track this properly)
                val daysUsingApp = if (user != null) {
                    val userCreatedDate = Date(user.createdAt)
                    val daysDiff = (Date().time - userCreatedDate.time) / (1000 * 60 * 60 * 24)
                    daysDiff.toInt() + 1
                } else 0
                
                _uiState.value = _uiState.value.copy(
                    user = user,
                    daysUsingApp = daysUsingApp,
                    totalCompletedHabits = completedHabits,
                    isLoading = false
                )
            }.collect()
        }
    }
    
    fun loadUser() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // Data will be loaded through the flow in observeUserData()
        }
    }
    
    fun saveUser(name: String, email: String, age: Int?, goals: String?) {
        viewModelScope.launch {
            try {
                val user = UserEntity(
                    name = name,
                    email = email,
                    age = age,
                    goals = goals
                )
                userRepository.insertUserLocal(user)
            } catch (e: Exception) {
                // Handle error - in a real app you'd show a snackbar or error message
            }
        }
    }
}

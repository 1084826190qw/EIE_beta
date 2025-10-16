package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.entities.HabitEntity
import com.goldemtime.app.data.repository.HabitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class HabitsUiState(
    val habits: List<HabitEntity> = emptyList(),
    val completedHabits: Int = 0,
    val totalHabits: Int = 0,
    val selectedDay: Int = 1,
    val isLoading: Boolean = true
)

@HiltViewModel
class HabitsViewModel @Inject constructor(
    private val habitRepository: HabitRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HabitsUiState())
    val uiState: StateFlow<HabitsUiState> = _uiState.asStateFlow()
    
    init {
        observeHabits()
    }
    
    private fun observeHabits() {
        viewModelScope.launch {
            habitRepository.getAllHabits().collect { allHabits ->
                val currentDay = _uiState.value.selectedDay
                val dayHabits = allHabits.filter { it.dayOfWeek == currentDay }
                val completedCount = dayHabits.count { it.isCompleted }
                
                _uiState.value = _uiState.value.copy(
                    habits = dayHabits,
                    completedHabits = completedCount,
                    totalHabits = dayHabits.size,
                    isLoading = false
                )
            }
        }
    }
    
    fun loadHabits() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            // Initialize default habits if none exist
            val existingHabits = habitRepository.getAllHabits()
            existingHabits.collect { habits ->
                if (habits.isEmpty()) {
                    habitRepository.initializeDefaultHabits()
                }
            }
        }
    }
    
    fun loadHabitsForDay(dayOfWeek: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(selectedDay = dayOfWeek)
            
            habitRepository.getHabitsByDay(dayOfWeek).collect { dayHabits ->
                val completedCount = dayHabits.count { it.isCompleted }
                
                _uiState.value = _uiState.value.copy(
                    habits = dayHabits,
                    completedHabits = completedCount,
                    totalHabits = dayHabits.size,
                    isLoading = false
                )
            }
        }
    }
    
    fun toggleHabitComplete(habitId: Long) {
        viewModelScope.launch {
            val currentHabits = _uiState.value.habits
            val habit = currentHabits.find { it.id == habitId }
            
            habit?.let {
                val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                val updatedHabit = it.copy(
                    isCompleted = !it.isCompleted,
                    completedDate = if (!it.isCompleted) currentDate else null
                )
                habitRepository.updateHabit(updatedHabit)
            }
        }
    }
}

package com.goldemtime.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldemtime.app.data.supabase.SupabaseService
import com.goldemtime.app.data.supabase.models.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SupabaseTestUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null,
    val connectionStatus: Boolean? = null
)

@HiltViewModel
class SupabaseTestViewModel @Inject constructor(
    private val supabaseService: SupabaseService
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(SupabaseTestUiState())
    val uiState: StateFlow<SupabaseTestUiState> = _uiState.asStateFlow()
    
    fun testConnection() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.testConnection()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    connectionStatus = result.isSuccess,
                    error = if (result.isFailure) result.exceptionOrNull()?.message else null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    connectionStatus = false,
                    error = e.message
                )
            }
        }
    }
    
    fun createUser(name: String, email: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.createUser(name, email)
                if (result.isSuccess) {
                    // Refresh the users list
                    loadUsers()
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
    
    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = supabaseService.getAllUsers()
                if (result.isSuccess) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        users = result.getOrNull() ?: emptyList(),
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
}

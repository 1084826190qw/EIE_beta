package com.goldemtime.app.service

import android.content.Context
import android.util.Log
import com.goldemtime.app.data.repository.BlockScheduleRepository
import com.goldemtime.app.data.repository.HabitRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ServiceInitializer @Inject constructor(
    @ApplicationContext private val context: Context,
    private val habitRepository: HabitRepository
) {
    
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    
    companion object {
        private const val TAG = "ServiceInitializer"
    }
    
    fun initialize() {
        Log.d(TAG, "Initializing services and data")
        
        scope.launch {
            try {
                // Initialize default habits if none exist
                val existingHabits = habitRepository.getAllHabits()
                existingHabits.collect { habits ->
                    if (habits.isEmpty()) {
                        Log.d(TAG, "Initializing default habits")
                        habitRepository.initializeDefaultHabits()
                    }
                }
                
                // Start monitoring services
                AppUsageMonitoringService.startService(context)
                AppBlockingService.startService(context)
                
                Log.d(TAG, "Services initialized successfully")
            } catch (e: Exception) {
                Log.e(TAG, "Error initializing services", e)
            }
        }
    }
}

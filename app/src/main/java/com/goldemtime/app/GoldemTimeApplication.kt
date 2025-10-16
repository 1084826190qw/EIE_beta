package com.goldemtime.app

import android.app.Application
import android.util.Log
import com.goldemtime.app.service.ServiceInitializer
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class GoldemTimeApplication : Application() {
    
    @Inject
    lateinit var serviceInitializer: ServiceInitializer
    
    companion object {
        private const val TAG = "GoldemTimeApplication"
    }
    
    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Application created")
        
        // Initialize services after Hilt injection is ready
        // This will be called after Hilt has set up all dependencies
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            serviceInitializer.initialize()
        }
    }
}

package com.goldemtime.app.service

import android.app.*
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.goldemtime.app.R
import com.goldemtime.app.data.repository.AppUsageRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@AndroidEntryPoint
class AppUsageMonitoringService : Service() {
    
    @Inject
    lateinit var appUsageRepository: AppUsageRepository
    
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var monitoringJob: Job? = null
    
    companion object {
        private const val TAG = "AppUsageMonitoringService"
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "app_usage_monitoring"
        private const val TIKTOK_PACKAGE = "com.zhiliaoapp.musically"
        
        fun startService(context: Context) {
            val intent = Intent(context, AppUsageMonitoringService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }
    }
    
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        startForeground(NOTIFICATION_ID, createNotification())
        startMonitoring()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Monitoreo de Aplicaciones",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Monitorea el uso de aplicaciones"
                setShowBadge(false)
            }
            
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("GoldemTime")
            .setContentText("Monitoreando uso de aplicaciones")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }
    
    private fun startMonitoring() {
        monitoringJob = serviceScope.launch {
            while (isActive) {
                try {
                    monitorAppUsage()
                    delay(5000) // Check every 5 seconds
                } catch (e: Exception) {
                    Log.e(TAG, "Error monitoring app usage", e)
                    delay(10000) // Wait longer on error
                }
            }
        }
    }
    
    private suspend fun monitorAppUsage() {
        val usageStatsManager = getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val currentTime = System.currentTimeMillis()
        val startTime = currentTime - 10000 // Check last 10 seconds
        
        val usageEvents = usageStatsManager.queryEvents(startTime, currentTime)
        val event = UsageEvents.Event()
        
        while (usageEvents.hasNextEvent()) {
            usageEvents.getNextEvent(event)
            
            if (event.eventType == UsageEvents.Event.ACTIVITY_RESUMED && 
                event.packageName == TIKTOK_PACKAGE) {
                
                Log.d(TAG, "TikTok app resumed at ${Date(event.timeStamp)}")
                recordTikTokAccess()
            }
        }
    }
    
    private suspend fun recordTikTokAccess() {
        try {
            appUsageRepository.recordAppAccess(
                packageName = TIKTOK_PACKAGE,
                appName = "TikTok"
            )
            Log.d(TAG, "Recorded TikTok access")
        } catch (e: Exception) {
            Log.e(TAG, "Error recording TikTok access", e)
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        monitoringJob?.cancel()
        serviceScope.cancel()
    }
}

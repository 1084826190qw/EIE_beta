package com.goldemtime.app.service

import android.app.*
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.goldemtime.app.R
import com.goldemtime.app.data.repository.BlockScheduleRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@AndroidEntryPoint
class AppBlockingService : Service() {
    
    @Inject
    lateinit var blockScheduleRepository: BlockScheduleRepository
    
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var blockingJob: Job? = null
    
    companion object {
        private const val TAG = "AppBlockingService"
        private const val NOTIFICATION_ID = 1002
        private const val CHANNEL_ID = "app_blocking"
        private const val TIKTOK_PACKAGE = "com.zhiliaoapp.musically"
        
        fun startService(context: Context) {
            val intent = Intent(context, AppBlockingService::class.java)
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
        startBlockingCheck()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Bloqueo de Aplicaciones",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Controla el bloqueo de aplicaciones según horarios"
                setShowBadge(false)
            }
            
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("GoldemTime")
            .setContentText("Monitoreando bloqueo de aplicaciones")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }
    
    private fun startBlockingCheck() {
        blockingJob = serviceScope.launch {
            while (isActive) {
                try {
                    checkAndEnforceBlocking()
                    delay(30000) // Check every 30 seconds
                } catch (e: Exception) {
                    Log.e(TAG, "Error checking blocking status", e)
                    delay(60000) // Wait longer on error
                }
            }
        }
    }
    
    private suspend fun checkAndEnforceBlocking() {
        val tikTokSchedule = blockScheduleRepository.getScheduleByPackage(TIKTOK_PACKAGE)
        
        if (tikTokSchedule?.isEnabled == true) {
            val isCurrentlyBlocked = checkIfCurrentlyBlocked(tikTokSchedule)
            
            if (isCurrentlyBlocked) {
                Log.d(TAG, "TikTok should be blocked right now")
                // In a real implementation, you would:
                // 1. Show an overlay to block the app
                // 2. Use accessibility services to prevent app usage
                // 3. Or use other methods to enforce blocking
                enforceBlocking()
            } else {
                Log.d(TAG, "TikTok is allowed right now")
            }
        }
    }
    
    private fun checkIfCurrentlyBlocked(schedule: com.goldemtime.app.data.entities.BlockScheduleEntity): Boolean {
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
    
    private fun enforceBlocking() {
        // This is a simplified implementation
        // In a real app, you would implement actual blocking mechanisms:
        // 1. Accessibility Service to intercept app launches
        // 2. Overlay window to block the screen
        // 3. Device Admin to disable apps
        // 4. Or other system-level blocking methods
        
        Log.d(TAG, "Enforcing TikTok blocking - this is a placeholder implementation")
        
        // For now, we'll just log the blocking attempt
        // In a production app, you would implement actual blocking here
    }
    
    override fun onDestroy() {
        super.onDestroy()
        blockingJob?.cancel()
        serviceScope.cancel()
    }
}

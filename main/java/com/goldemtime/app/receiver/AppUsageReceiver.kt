package com.goldemtime.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.goldemtime.app.service.AppUsageMonitoringService

class AppUsageReceiver : BroadcastReceiver() {
    
    companion object {
        private const val TAG = "AppUsageReceiver"
    }
    
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            Intent.ACTION_PACKAGE_REPLACED -> {
                Log.d(TAG, "Iniciando servicio de monitoreo después de: ${intent.action}")
                startMonitoringService(context)
            }
        }
    }
    
    private fun startMonitoringService(context: Context) {
        val serviceIntent = Intent(context, AppUsageMonitoringService::class.java)
        try {
            context.startService(serviceIntent)
            Log.d(TAG, "Servicio de monitoreo iniciado exitosamente")
        } catch (e: Exception) {
            Log.e(TAG, "Error al iniciar servicio de monitoreo", e)
        }
    }
}

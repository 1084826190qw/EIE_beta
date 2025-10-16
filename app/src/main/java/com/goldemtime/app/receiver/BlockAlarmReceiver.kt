package com.goldemtime.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.goldemtime.app.service.AppBlockingService

class BlockAlarmReceiver : BroadcastReceiver() {
    
    companion object {
        private const val TAG = "BlockAlarmReceiver"
    }
    
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED -> {
                Log.d(TAG, "Boot completed, starting blocking service")
                AppBlockingService.startService(context)
            }
            "com.goldemtime.app.BLOCK_ALARM" -> {
                Log.d(TAG, "Block alarm triggered")
                // Handle scheduled blocking
                AppBlockingService.startService(context)
            }
        }
    }
}

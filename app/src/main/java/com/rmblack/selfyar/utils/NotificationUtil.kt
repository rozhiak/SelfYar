package com.rmblack.selfyar.utils

import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.graphics.Color
import android.os.Build

const val CHANNEL_ID = "CHANNEL_ID"

const val CHANNEL_NAME = "Buy & Sell Notification"

const val CHANNEL_DESCRIPTION = "Channel for notifying about buy or sell requests"

fun Activity.createNotificationChannel() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val notificationChannel = NotificationChannel(
            CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_HIGH
        )

        notificationChannel.enableVibration(true)
        notificationChannel.vibrationPattern = longArrayOf(500, 500)

        notificationChannel.description = CHANNEL_DESCRIPTION

        val notificationManager = this.getSystemService(
            NotificationManager::class.java
        )
        notificationManager.createNotificationChannel(notificationChannel)
    }
}
package com.rmblack.selfyar.services

import android.Manifest
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.rmblack.selfyar.R
import com.rmblack.selfyar.activities.MainActivity
import com.rmblack.selfyar.repository.Repository
import com.rmblack.selfyar.utils.CHANNEL_ID
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SelfYarMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var repository: Repository

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        sendTokenToServer(token)
    }

    private fun sendTokenToServer(fcmToken: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val userAccessToken = getAccessToken()
            if (userAccessToken.isNotBlank()) {
                repository.registerFcmToken(
                    getAccessToken(),
                    fcmToken
                )
            }
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        message.notification?.let { notification ->
            val title = notification.title
            val body = notification.body
            if (title.isNullOrBlank() || body.isNullOrBlank()) return
            showNotification(
                notification.title!!,
                notification.body!!
            )
        }
    }

    private fun showNotification(
        title: String,
        message: String
    ) {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(message)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setAutoCancel(false)
            .build()

        if (
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) return
        val notificationID = System.currentTimeMillis().toInt()
        NotificationManagerCompat.from(this).notify(notificationID, notification)
    }

    private suspend fun getAccessToken(): String {
        val preferences = application.dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

}
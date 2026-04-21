package com.example.ekasistudentsmarkethub.util

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        
        // Handle push notifications
        remoteMessage.notification?.let {
            val notificationHelper = NotificationHelper(applicationContext)
            notificationHelper.showNotification(
                it.title ?: "New Notification",
                it.body ?: "You have a new message from eKasi Hub"
            )
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // Send token to server if needed
    }
}

package com.example.ekasistudentsmarkethub.util

import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.WearableListenerService

class WearableSyncService : WearableListenerService() {
    override fun onDataChanged(dataEvents: DataEventBuffer) {
        super.onDataChanged(dataEvents)
        // Handle data syncing from wearable devices (IoT)
        // This allows student notifications or marketplace alerts to show on a watch
    }
}

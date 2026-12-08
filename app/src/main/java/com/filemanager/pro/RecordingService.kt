package com.filemanager.pro

import android.app.*
import android.content.Intent
import android.media.MediaRecorder
import android.os.IBinder
import androidx.core.app.NotificationCompat

class RecordingService : Service() {
    private var mediaRecorder: MediaRecorder? = null
    private val CHANNEL_ID = "sync_service_channel"
    private val NOTIF_ID = 1

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            "START" -> startRecording()
            "STOP" -> stopRecording()
        }
        return START_STICKY
    }

    private fun startRecording() {
        createNotificationChannel()
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("File Manager Pro")
            .setContentText("Sync service running...")
            .setSmallIcon(android.R.drawable.ic_popup_sync)
            .setOngoing(true)
            .build()
        startForeground(NOTIF_ID, notification)

        mediaRecorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(getOutputFilePath())
            prepare()
            start()
        }
    }

    private fun stopRecording() {
        mediaRecorder?.apply { stop(); release() }
        mediaRecorder = null
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun getOutputFilePath(): String {
        val dir = getExternalFilesDir(null)
        return "${dir?.absolutePath}/recording_${System.currentTimeMillis()}.mp4"
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Sync Service",
            NotificationManager.IMPORTANCE_LOW
        ).apply { description = "Background sync service" }
        getSystemService(NotificationManager::class.java)
            .createNotificationChannel(channel)
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

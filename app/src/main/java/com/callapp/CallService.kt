package com.callapp
import android.app.*
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat
class CallService: Service() {
 private var wake: PowerManager.WakeLock? = null
 override fun onBind(i: Intent?): IBinder? = null
 override fun onStartCommand(i: Intent?, f: Int, id: Int): Int {
  val ch = "call"
  val nm = getSystemService(NotificationManager::class.java)
  nm.createNotificationChannel(NotificationChannel(ch, "Call", NotificationManager.IMPORTANCE_LOW))
  val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
  val n = NotificationCompat.Builder(this, ch)
   .setContentTitle("Call em andamento")
   .setContentText("Toque para voltar para a call")
   .setSmallIcon(android.R.drawable.sym_call_outgoing)
   .setContentIntent(open).setOngoing(true).build()
  if (Build.VERSION.SDK_INT >= 29)
   startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE)
  else startForeground(1, n)
  wake = (getSystemService(POWER_SERVICE) as PowerManager)
   .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "callapp:call").apply { acquire(4*60*60*1000L) }
  return START_STICKY
 }
 override fun onDestroy() { wake?.release(); super.onDestroy() }
}

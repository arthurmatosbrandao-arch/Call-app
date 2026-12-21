package com.callapp
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.webkit.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
class MainActivity: AppCompatActivity() {
 private lateinit var web: WebView
 override fun onCreate(b: Bundle?) {
  super.onCreate(b)
  val perms = mutableListOf(Manifest.permission.RECORD_AUDIO)
  if (Build.VERSION.SDK_INT >= 33) perms.add(Manifest.permission.POST_NOTIFICATIONS)
  ActivityCompat.requestPermissions(this, perms.toTypedArray(), 1)
  web = WebView(this)
  setContentView(web)
  web.settings.javaScriptEnabled = true
  web.settings.mediaPlaybackRequiresUserGesture = false
  web.settings.domStorageEnabled = true
  web.webChromeClient = object: WebChromeClient() {
   override fun onPermissionRequest(req: PermissionRequest) {
    runOnUiThread { req.grant(req.resources) }
   }
  }
  web.webViewClient = WebViewClient()
  val url = intent.getStringExtra("url") ?: "https://clan-defendant-exists-empire.trycloudflare.com"
  web.loadUrl(url)
  ContextCompat.startForegroundService(this, Intent(this, CallService::class.java))
 }
 // Nao pausa o WebView ao sair do app: e isso que mantem a call viva
 override fun onPause() { super.onPause() }
 override fun onResume() { super.onResume(); web.onResume() }
}

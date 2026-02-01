package com.example.applocker

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

// MainActivity bridges Flutter -> Android native via MethodChannel "app_locker".
// We register the MethodChannel in `configureFlutterEngine` to ensure the FlutterEngine
// has been created by the time we set the handler (more reliable than using `onCreate`).
class MainActivity: FlutterActivity() {
    private val CHANNEL = "app_locker"

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            when (call.method) {
                "lockApp" -> {
                    val packageName = call.argument<String>("packageName") ?: ""
                    val unlockTs = call.argument<Number>("unlockTimestamp")?.toLong() ?: 0L
                    LockStorage.init(applicationContext)
                    LockStorage.saveLock(packageName, unlockTs)
                    result.success(null)
                }
                "openOverlayPermission" -> {
                    // Direct user to overlay permission screen
                    val intent = Intent()
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        intent.action = Settings.ACTION_MANAGE_OVERLAY_PERMISSION
                        intent.data = Uri.parse("package:" + applicationContext.packageName)
                        startActivity(intent)
                    }
                    result.success(null)
                }
                "openUsagePermission" -> {
                    // Direct user to usage access settings
                    val intent = Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
                    startActivity(intent)
                    result.success(null)
                }
                "openAccessibilitySettings" -> {
                    val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                    startActivity(intent)
                    result.success(null)
                }
                else -> result.notImplemented()
            }
        }
    }
}

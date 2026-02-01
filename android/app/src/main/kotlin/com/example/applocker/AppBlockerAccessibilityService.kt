package com.example.applocker

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.view.accessibility.AccessibilityEvent
import android.os.Handler
import android.os.Looper

// AccessibilityService monitors foreground window changes.
class AppBlockerAccessibilityService : AccessibilityService() {

    private var overlayManager: OverlayManager? = null
    private val handler = Handler(Looper.getMainLooper())

    override fun onServiceConnected() {
        super.onServiceConnected()
        overlayManager = OverlayManager(applicationContext)
        val info = AccessibilityServiceInfo()
        info.eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED or AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC
        info.notificationTimeout = 100
        serviceInfo = info
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        val pkg = event.packageName?.toString() ?: return

        // Ensure storage is initialized
        LockStorage.init(applicationContext)
        val lockedPkg = LockStorage.getLockedPackage()
        val unlockTs = LockStorage.getUnlockTs()
        val now = System.currentTimeMillis()

        if (lockedPkg != null && lockedPkg == pkg) {
            if (now < unlockTs) {
                // Show overlay immediately to block user interaction
                handler.post {
                    overlayManager?.showOverlay("This app is locked until ${java.text.DateFormat.getDateTimeInstance().format(java.util.Date(unlockTs))}")
                }
            } else {
                // Lock expired: remove overlay and clear storage
                handler.post {
                    overlayManager?.removeOverlay()
                    LockStorage.clearLock()
                }
            }
        } else {
            // If not the locked package, ensure overlay is not lingering
            handler.post {
                overlayManager?.removeOverlay()
            }
        }
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        overlayManager?.removeOverlay()
        overlayManager = null
        super.onDestroy()
    }
}

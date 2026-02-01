package com.example.applocker

import android.content.Context
import android.graphics.Color
import android.os.Build
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView

// OverlayManager creates and controls a full-screen overlay using WindowManager.
class OverlayManager(private val context: Context) {
    private var windowManager: WindowManager? = null
    private var overlayView: View? = null

    fun showOverlay(message: String) {
        if (overlayView != null) return // already shown
        windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager

        val layoutParams = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else
                WindowManager.LayoutParams.TYPE_PHONE,
            // Do NOT set FLAG_NOT_FOCUSABLE so the overlay can receive touches and block interaction.
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or WindowManager.LayoutParams.FLAG_FULLSCREEN,
            android.graphics.PixelFormat.TRANSLUCENT
        )

        layoutParams.gravity = Gravity.CENTER

        val container = LinearLayout(context)
        container.setBackgroundColor(Color.parseColor("#CC000000"))
        container.orientation = LinearLayout.VERTICAL
        container.gravity = Gravity.CENTER

        val text = TextView(context)
        text.setTextColor(Color.WHITE)
        text.textSize = 18f
        text.text = message
        text.setPadding(40, 40, 40, 40)

        container.addView(text)

        overlayView = container
        try {
            windowManager?.addView(overlayView, layoutParams)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun removeOverlay() {
        if (overlayView == null) return
        try {
            windowManager?.removeView(overlayView)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        overlayView = null
    }
}

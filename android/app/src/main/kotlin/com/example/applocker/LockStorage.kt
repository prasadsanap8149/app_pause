package com.example.applocker

import android.content.Context
import android.content.SharedPreferences

// Simple SharedPreferences-based storage for lock rules.
object LockStorage {
    private const val PREFS = "applock_prefs"
    private const val KEY_PACKAGE = "locked_package"
    private const val KEY_UNLOCK = "unlock_ts"

    private var prefs: SharedPreferences? = null

    fun init(context: Context) {
        if (prefs == null) prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
    }

    fun saveLock(packageName: String, unlockTs: Long) {
        prefs?.edit()?.putString(KEY_PACKAGE, packageName)?.putLong(KEY_UNLOCK, unlockTs)?.apply()
    }

    fun getLockedPackage(): String? = prefs?.getString(KEY_PACKAGE, null)

    fun getUnlockTs(): Long = prefs?.getLong(KEY_UNLOCK, 0L) ?: 0L

    fun clearLock() {
        prefs?.edit()?.remove(KEY_PACKAGE)?.remove(KEY_UNLOCK)?.apply()
    }
}

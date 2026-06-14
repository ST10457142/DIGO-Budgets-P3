package com.digobudgets.utils

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("digo_session", Context.MODE_PRIVATE)

    fun saveSession(userId: Int, username: String) {
        prefs.edit()
            .putInt("user_id", userId)
            .putString("username", username)
            .putBoolean("logged_in", true)
            .apply()
    }

    fun getUserId(): Int = prefs.getInt("user_id", -1)
    fun getUsername(): String = prefs.getString("username", "") ?: ""
    fun isLoggedIn(): Boolean = prefs.getBoolean("logged_in", false)

    fun clearSession() = prefs.edit().clear().apply()
}

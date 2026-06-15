package com.example.moneyfy.util

import android.content.Context

object UserSession {
    private const val PREFS = "moneyfy_session"
    private const val USER_ID = "user_id"
    private const val FULL_NAME = "full_name"

    fun save(context: Context, userId: Int, fullName: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(USER_ID, userId)
            .putString(FULL_NAME, fullName)
            .apply()
    }

    fun userId(context: Context): Int {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(USER_ID, -1)
    }

    fun fullName(context: Context): String {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(FULL_NAME, "User") ?: "User"
    }

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
    }
}

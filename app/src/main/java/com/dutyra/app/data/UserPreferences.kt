package com.dutyra.app.data

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("dutyra_user", Context.MODE_PRIVATE)

    fun registerUser(name: String, email: String, password: String) {
        prefs.edit()
            .putString("user_name", name.trim())
            .putString("user_email", email.trim())
            .putString("user_password", password)
            .putBoolean("is_registered", true)
            .apply()
    }

    fun isRegistered(): Boolean = prefs.getBoolean("is_registered", false)

    fun getUserName(): String = prefs.getString("user_name", "") ?: ""

    fun getUserEmail(): String = prefs.getString("user_email", "") ?: ""
}

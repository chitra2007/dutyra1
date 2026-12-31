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
            .putBoolean("is_logged_in", true)
            .apply()
    }

    fun validateLogin(email: String, password: String): Boolean {
        val savedEmail = prefs.getString("user_email", "") ?: ""
        val savedPassword = prefs.getString("user_password", "") ?: ""
        val valid = savedEmail.equals(email.trim(), ignoreCase = true) && savedPassword == password
        if (valid) {
            prefs.edit().putBoolean("is_logged_in", true).apply()
        }
        return valid
    }

    fun resetPassword(email: String, newPassword: String): Boolean {
        val savedEmail = prefs.getString("user_email", "") ?: ""
        if (!savedEmail.equals(email.trim(), ignoreCase = true)) {
            return false
        }
        prefs.edit().putString("user_password", newPassword).apply()
        return true
    }

    fun isRegistered(): Boolean = prefs.getBoolean("is_registered", false)

    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)

    fun getUserName(): String = prefs.getString("user_name", "") ?: ""

    fun getUserEmail(): String = prefs.getString("user_email", "") ?: ""

    fun updateUserName(newName: String) {
        prefs.edit().putString("user_name", newName.trim()).apply()
    }

    fun logout() {
        prefs.edit().putBoolean("is_logged_in", false).apply()
    }
}

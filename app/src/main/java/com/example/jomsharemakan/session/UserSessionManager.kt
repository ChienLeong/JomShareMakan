package com.example.jomsharemakan.session

import android.content.Context

class UserSessionManager(context: Context) {

    private val prefs = context.getSharedPreferences("jomsharemakan_prefs", Context.MODE_PRIVATE)

    fun saveRole(role: String) {
        prefs.edit().putString(KEY_ROLE, role).apply()
    }

    fun getRole(): String? {
        return prefs.getString(KEY_ROLE, null)
    }

    fun clearRole() {
        prefs.edit().remove(KEY_ROLE).apply()
    }

    companion object {
        const val ROLE_DONOR = "DONOR"
        const val ROLE_CHARITY = "CHARITY"
        private const val KEY_ROLE = "selected_role"
    }
}
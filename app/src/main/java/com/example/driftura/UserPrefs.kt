package com.example.driftura

import android.content.Context
import androidx.core.content.edit

object UserPrefs {

    private const val PREF_NAME = "driftura_user_prefs"
    private const val KEY_NAME = "user_name"
    private const val KEY_DOB = "user_dob"

    fun saveUser(context: Context, name: String, dob: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putString(KEY_NAME, name)
            putString(KEY_DOB, dob)
        }
    }

    fun getName(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_NAME, null)
    }

    fun isUserCreated(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.contains(KEY_NAME)
    }

    fun clearUser(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            clear()
        }
    }
}

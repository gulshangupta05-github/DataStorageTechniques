package com.example.datastoragetechniques.repo

import android.content.Context
import android.content.SharedPreferences

class AuthRepository(private val context: Context) {
    // SharedPrefs instance
    private val prefs : SharedPreferences = context.getSharedPreferences("AuthPrefs" , Context.MODE_PRIVATE)


    // Constants for keys (typo-proof)
    companion object {
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"
    }
    // Save function (synchronous, but apply() async save karta hai)
    fun saveCredentials(username : String , password : String){
        prefs.edit().apply{
            putString(KEY_USERNAME, username)
            putString(KEY_PASSWORD,password)
            apply() // Background mein save, commit() se better (no blocking UI)
        }
    }

    // Load function (with defaults)
    fun getCredentials(): Pair<String?, String?> {
        val username = prefs.getString(KEY_USERNAME, null)
        val password = prefs.getString(KEY_PASSWORD, null)
        return Pair(username, password)
    }

    // Check if credentials exist
    fun hasCredentials(): Boolean = prefs.contains(KEY_USERNAME)

}
package com.hobbyclub.weer.data

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest

/**
 * Lokale ledenadministratie + sessie via SharedPreferences.
 * Voorkomt dubbele registraties op basis van e-mailadres.
 * Wachtwoorden worden opgeslagen als SHA-256 hash.
 */
class UserStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    data class Result(val success: Boolean, val message: String)

    fun register(email: String, password: String): Result {
        val normalized = email.trim().lowercase()
        if (normalized.isEmpty() || !normalized.contains("@") || !normalized.contains(".")) {
            return Result(false, "Vul een geldig e-mailadres in.")
        }
        if (password.length < 4) {
            return Result(false, "Wachtwoord moet minstens 4 tekens zijn.")
        }
        val users = loadUsers()
        if (findIndexByEmail(users, normalized) >= 0) {
            return Result(false, "Dit e-mailadres is al geregistreerd.")
        }
        val user = JSONObject().apply {
            put("email", normalized)
            put("passwordHash", sha256(password))
            put("createdAt", System.currentTimeMillis())
        }
        users.put(user)
        prefs.edit().putString(KEY_USERS, users.toString()).apply()
        setSession(normalized)
        return Result(true, "Account aangemaakt.")
    }

    fun login(email: String, password: String): Result {
        val normalized = email.trim().lowercase()
        val users = loadUsers()
        val idx = findIndexByEmail(users, normalized)
        if (idx < 0) {
            return Result(false, "Geen account gevonden met dit e-mailadres.")
        }
        val storedHash = users.getJSONObject(idx).getString("passwordHash")
        if (storedHash != sha256(password)) {
            return Result(false, "Onjuist wachtwoord.")
        }
        setSession(normalized)
        return Result(true, "Ingelogd.")
    }

    fun logout() {
        prefs.edit().remove(KEY_SESSION).apply()
    }

    fun currentSession(): String? = prefs.getString(KEY_SESSION, null)

    fun isLoggedIn(): Boolean = currentSession() != null

    private fun setSession(email: String) {
        prefs.edit().putString(KEY_SESSION, email).apply()
    }

    private fun loadUsers(): JSONArray {
        val raw = prefs.getString(KEY_USERS, "[]") ?: "[]"
        return try {
            JSONArray(raw)
        } catch (_: Exception) {
            JSONArray()
        }
    }

    private fun findIndexByEmail(arr: JSONArray, email: String): Int {
        for (i in 0 until arr.length()) {
            if (arr.getJSONObject(i).optString("email") == email) return i
        }
        return -1
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }

    companion object {
        private const val PREFS_NAME = "wdh_prefs"
        private const val KEY_USERS = "users_v1"
        private const val KEY_SESSION = "session_email"
    }
}

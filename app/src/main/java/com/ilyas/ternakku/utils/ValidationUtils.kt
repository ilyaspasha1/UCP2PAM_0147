package com.ilyas.ternakku.utils

import android.util.Patterns

object ValidationUtils {
    fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 8
    }

    fun isNotEmpty(text: String): Boolean {
        return text.trim().isNotEmpty()
    }
}

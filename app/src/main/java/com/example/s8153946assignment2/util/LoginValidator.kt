package com.example.s8153946assignment2.util

object LoginValidator {
    fun validateLogin(name: String, password: String): Boolean {
        if (name.isBlank()) return false
        if (password.length < 6) return false
        return true
    }
}

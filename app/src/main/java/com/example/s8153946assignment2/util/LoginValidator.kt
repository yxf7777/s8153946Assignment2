// 🧪 Unit Test: LoginValidatorTest
// This file contains basic test cases to verify login validation logic,
// including success with valid credentials, and failure with empty or short passwords.
package com.example.s8153946assignment2.util

object LoginValidator {
    fun validateLogin(name: String, password: String): Boolean {
        if (name.isBlank()) return false
        if (password.length < 6) return false
        return true
    }
}

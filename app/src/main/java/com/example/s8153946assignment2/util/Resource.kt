// 🧠 Resource.kt
// Generic sealed class for representing data loading states in UI.
// Used to wrap data responses with Loading, Success, or Error states.
package com.example.s8153946assignment2.util

// An encapsulation class used to uniformly represent data loading status
sealed class Resource<out T> {
    // Loading status
    class Loading<out T> : Resource<T>()

    // Successful status (including returned data)
    data class Success<out T>(val data: T) : Resource<T>()

    // Error status (including error message)
    data class Error(val message: String) : Resource<Nothing>()
}

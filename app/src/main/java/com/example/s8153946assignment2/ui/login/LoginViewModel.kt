package com.example.s8153946assignment2.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.s8153946assignment2.data.repository.MovieRepository
import com.example.s8153946assignment2.util.LoginValidator
import com.example.s8153946assignment2.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _loginState = MutableLiveData<Resource<Boolean>>()
    val loginState: LiveData<Resource<Boolean>> = _loginState

    fun login(username: String, password: String) {
        if (!LoginValidator.validateLogin(username, password)) {
            _loginState.value = Resource.Error("Invalid input: please check your username or password")
            return
        }

        viewModelScope.launch {
            try {
                _loginState.value = Resource.Loading<Boolean>()
                kotlinx.coroutines.delay(1000)
                if (username.lowercase() == "rocky" && password == "8153946") {
                    _loginState.value = Resource.Success(true)
                } else {
                    _loginState.value = Resource.Error("Incorrect username or password")
                }
            } catch (e: Exception) {
                _loginState.value = Resource.Error("Unexpected error: ${e.message}")
            }
        }
    }
}

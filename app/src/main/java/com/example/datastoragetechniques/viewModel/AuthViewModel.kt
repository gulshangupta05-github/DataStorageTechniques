package com.example.datastoragetechniques.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.datastoragetechniques.repo.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository): ViewModel() {

    // LiveData for UI output (immutable for View)
    private val _credentials = MutableLiveData<String>()
    val credentials: LiveData<String> = _credentials

// Save function (coroutine safe, though SharedPrefs sync hai)

    fun saveCredentials (username :String , password : String){
        viewModelScope.launch {
            if (username.isBlank() || password.length <6){
                _credentials.value = "Error Invalid Input"
                return@launch
            }
        }
        repository.saveCredentials(username, password)
        _credentials.value = "Saved : $username / $password" // Mask password in real
    }
    fun loadCredentials() {
        viewModelScope.launch {
            val (username, password) = repository.getCredentials()
            if (username != null && password != null) {
                _credentials.value = "Loaded: $username / ***"  // Password mask for security
            } else {
                _credentials.value = "No credentials found."
            }
        }
    }
}


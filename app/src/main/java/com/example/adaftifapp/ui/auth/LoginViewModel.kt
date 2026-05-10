package com.example.adaftifapp.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.session.UserPreferences
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.Profile
import com.example.adaftifapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepo: AuthRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {

    private val _loginResult = MutableLiveData<Resource<Profile>>()
    val loginResult: LiveData<Resource<Profile>> = _loginResult

    fun login(email: String, password: String) {
        _loginResult.value = Resource.Loading
        viewModelScope.launch {
            val result = authRepo.login(email, password)
            result.onSuccess { profile ->
                userPreferences.saveSession(profile.id, profile.role, profile.nama)
                _loginResult.value = Resource.Success(profile)
            }
            result.onFailure { error ->
                _loginResult.value = Resource.Error(error.message ?: "Login gagal")
            }
        }
    }
}

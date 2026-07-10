package com.packersmovers.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.packersmovers.app.data.remote.ApiResult
import com.packersmovers.app.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val loading: Boolean = false,
    val error: String? = null,
    val loggedInRole: String? = null // "customer" | "mover" | null
)

sealed class SessionCheck {
    object Checking : SessionCheck()
    data class LoggedIn(val role: String) : SessionCheck()
    object LoggedOut : SessionCheck()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _sessionCheck = MutableStateFlow<SessionCheck>(SessionCheck.Checking)
    val sessionCheck: StateFlow<SessionCheck> = _sessionCheck.asStateFlow()

    init {
        checkSession()
    }

    fun checkSession() {
        viewModelScope.launch {
            val loggedIn = repo.isLoggedIn()
            _sessionCheck.value = if (loggedIn) {
                SessionCheck.LoggedIn(repo.getRole() ?: "customer")
            } else {
                SessionCheck.LoggedOut
            }
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "Enter both email and password")
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(loading = true, error = null)
            when (val result = repo.login(email, password)) {
                is ApiResult.Success -> _uiState.value = AuiSuccess(result.data.role)
                is ApiResult.Error -> _uiState.value = _uiState.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun register(name: String, email: String, phone: String, password: String, role: String) {
        if (listOf(name, email, phone, password).any { it.isBlank() }) {
            _uiState.value = _uiState.value.copy(error = "Please fill in all fields")
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(loading = true, error = null)
            when (val result = repo.register(name, email, phone, password, role)) {
                is ApiResult.Success -> _uiState.value = AuiSuccess(result.data.role)
                is ApiResult.Error -> _uiState.value = _uiState.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun consumeLoginSuccess() {
        _uiState.value = AuthUiState()
    }

    private fun AuiSuccess(role: String) = AuthUiState(loading = false, error = null, loggedInRole = role)
}

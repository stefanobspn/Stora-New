package dev.stefano.storanew.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import dev.stefano.storanew.domain.model.User
import dev.stefano.storanew.domain.repository.UserRepository
import dev.stefano.storanew.domain.session.UserSessionManager

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val sessionManager: UserSessionManager
) : ViewModel() {

    val currentUser: StateFlow<User?> = sessionManager.currentUser

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError.asStateFlow()

    fun clearError() {
        _authError.value = null
    }

    fun registerUser(username: String, email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val existingEmail = userRepository.getUserByEmail(email)
                if (existingEmail != null) {
                    _authError.value = "Email is already registered!"
                    return@launch
                }
                
                val existingUsername = userRepository.getUserByUsername(username)
                if (existingUsername != null) {
                    _authError.value = "Username is already taken!"
                    return@launch
                }
                
                val userId = userRepository.registerUser(username, email, password)
                if (userId > 0) {
                    val newUser = User(id = userId, username = username, email = email)
                    sessionManager.setSession(newUser)
                    _authError.value = null
                    onSuccess()
                } else {
                    _authError.value = "Registration failed."
                }
            } catch (e: Exception) {
                _authError.value = e.localizedMessage ?: "Registration failed."
            }
        }
    }

    fun verifyEmailExists(email: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val user = userRepository.getUserByEmail(email)
            onResult(user != null)
        }
    }

    fun authenticateUser(email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val userEntity = userRepository.getUserByEmail(email)
            if (userEntity != null && userEntity.passwordHash == password) {
                val user = userEntity.toDomain()
                sessionManager.setSession(user)
                _authError.value = null
                onSuccess()
            } else {
                _authError.value = "Incorrect password!"
            }
        }
    }

    fun signOut() {
        sessionManager.setSession(null)
    }
}

package com.example.userexplorer.presentation.userlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userexplorer.data.mock.MockApi
import com.example.userexplorer.data.model.User
import com.example.userexplorer.data.repository.UserRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository = UserRepository(MockApi())

    // Intent channel (for user actions)
    private val _userIntent = Channel<UserIntent>(Channel.UNLIMITED)

    // Expose UI state as StateFlow
    private val _uiState = MutableStateFlow(UserUiState())
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    init {
        handleIntents()
    }

    private fun handleIntents() {
        viewModelScope.launch {
            _userIntent.consumeAsFlow().collect { intent ->
                when (intent) {
                    is UserIntent.LoadUsers -> loadUsers()
                    is UserIntent.RefreshUsers -> loadUsers()
                }
            }
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            repository.getUsers().collect { result ->
                when (result) {
                    is com.example.userexplorer.data.repository.Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                    com.example.userexplorer.data.repository.Result.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }
                    is com.example.userexplorer.data.repository.Result.Success<*> -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            users = result.data as List<User>,
                            error = null
                        )
                    }
                }
            }
        }
    }

    // Function to send intents
    fun sendIntent(intent: UserIntent) {
        viewModelScope.launch {
            _userIntent.send(intent)
        }
    }
}
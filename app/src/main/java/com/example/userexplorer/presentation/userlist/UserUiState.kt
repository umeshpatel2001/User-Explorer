package com.example.userexplorer.presentation.userlist

import com.example.userexplorer.data.model.User


data class UserUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)
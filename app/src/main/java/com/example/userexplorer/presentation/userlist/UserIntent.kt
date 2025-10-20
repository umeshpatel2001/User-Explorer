package com.example.userexplorer.presentation.userlist

sealed class UserIntent {
    object LoadUsers : UserIntent()
    object RefreshUsers : UserIntent()
}
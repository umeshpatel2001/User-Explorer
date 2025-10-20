package com.example.userexplorer.data.repository

import com.example.userexplorer.data.mock.MockApi
import com.example.userexplorer.data.model.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepository(
    private val api: MockApi
) {

    fun getUsers(): Flow<Result<List<User>>> = flow {
        emit(Result.loading())
        delay(500)

        try {
            val users = api.getUsers()
            emit(Result.success(users))
        } catch (e: Exception) {
            emit(Result.error(e.message ?: "Unknown error"))
        }
    }
}
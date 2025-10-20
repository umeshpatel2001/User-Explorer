package com.example.userexplorer.data.mock

import com.example.userexplorer.data.model.User
import kotlinx.coroutines.delay
import kotlin.random.Random

class MockApi {

    suspend fun getUsers(): List<User> {
        // Simulate network delay
        delay(2000)

        // Randomly throw an error (30% chance)
        if (Random.nextFloat() < 0.3f) {
            throw Exception("Failed to fetch users. Please try again.")
        }

        // Otherwise return mock data
        return listOf(
            User(1, "John Doe", "john.doe@example.com"),
            User(2, "Jane Smith", "jane.smith@example.com"),
            User(3, "Alice Johnson", "alice.johnson@example.com"),
            User(4, "Bob Brown", "bob.brown@example.com"),
            User(5, "Charlie Wilson", "charlie.wilson@example.com")
        )
    }
}
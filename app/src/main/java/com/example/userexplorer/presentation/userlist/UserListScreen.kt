package com.example.userexplorer.presentation.userlist

import android.view.Surface
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.userexplorer.data.model.User

@Composable
fun UserScreen(viewModel: UserViewModel = viewModel()) {

    val state = viewModel.uiState.collectAsState()

    // Send intent when screen loads for the first time
    LaunchedEffect(Unit) {
        viewModel.sendIntent(UserIntent.LoadUsers)
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        when {
            state.value.isLoading -> LoadingScreen()
            state.value.error != null -> ErrorScreen(
                message = state.value.error ?: "Unknown Error",
                onRetry = { viewModel.sendIntent(UserIntent.RefreshUsers) }
            )

            else -> UserList(users = state.value.users, onRefresh = {
                viewModel.sendIntent(UserIntent.RefreshUsers)
            })
        }
    }
}

@Composable
fun LoadingScreen() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorScreen(message: String, onRetry: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = message, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onRetry) {
                Text("Retry")
            }
        }
    }
}

@Composable
fun UserList(users: List<User>, onRefresh: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Button(
            onClick = onRefresh,
            modifier = Modifier
                .padding(8.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Text("Refresh")
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(users) { user ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "👤 ${user.name}", style = MaterialTheme.typography.titleMedium)
                        Text(text = "✉️ ${user.email}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
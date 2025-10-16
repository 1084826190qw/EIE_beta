package com.goldemtime.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.goldemtime.app.data.supabase.models.User
import com.goldemtime.app.ui.viewmodel.SupabaseTestViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupabaseTestScreen(
    viewModel: SupabaseTestViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Supabase Test",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Test connection button
        Button(
            onClick = { viewModel.testConnection() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Test Connection")
        }
        
        // Create user section
        Card {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Create User",
                    style = MaterialTheme.typography.titleMedium
                )
                
                var name by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth()
                )
                
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth()
                )
                
                Button(
                    onClick = { 
                        if (name.isNotBlank() && email.isNotBlank()) {
                            viewModel.createUser(name, email)
                            name = ""
                            email = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Create User")
                }
            }
        }
        
        // Load users button
        Button(
            onClick = { viewModel.loadUsers() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load Users")
        }
        
        // Status and users list
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            
            uiState.error != null -> {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = "Error: ${uiState.error}",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            
            uiState.users.isNotEmpty() -> {
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Users (${uiState.users.size})",
                            style = MaterialTheme.typography.titleMedium
                        )
                        
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(uiState.users) { user ->
                                UserItem(user = user)
                            }
                        }
                    }
                }
            }
        }
        
        // Connection status
        if (uiState.connectionStatus != null) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (uiState.connectionStatus == true) 
                        MaterialTheme.colorScheme.primaryContainer 
                    else 
                        MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = if (uiState.connectionStatus == true) "Connected to Supabase" else "Failed to connect",
                    modifier = Modifier.padding(16.dp),
                    color = if (uiState.connectionStatus == true) 
                        MaterialTheme.colorScheme.onPrimaryContainer 
                    else 
                        MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    }
}

@Composable
private fun UserItem(user: User) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = user.email,
                style = MaterialTheme.typography.bodySmall
            )
            if (user.age != null) {
                Text(
                    text = "Age: ${user.age}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

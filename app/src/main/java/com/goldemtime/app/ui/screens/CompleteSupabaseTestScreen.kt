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
import com.goldemtime.app.data.supabase.models.*
import com.goldemtime.app.ui.viewmodel.CompleteSupabaseTestViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompleteSupabaseTestScreen(
    viewModel: CompleteSupabaseTestViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Supabase Complete Test",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Test all connections button
        Button(
            onClick = { viewModel.testAllConnections() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Test All Connections")
        }
        
        // Create sample data buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.createSampleUser() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Create User")
            }
            
            Button(
                onClick = { viewModel.createSampleHabit() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Create Habit")
            }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.createSampleAppUsage() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Create App Usage")
            }
            
            Button(
                onClick = { viewModel.createSampleBlockSchedule() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Create Block Schedule")
            }
        }
        
        // Load all data button
        Button(
            onClick = { viewModel.loadAllData() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load All Data")
        }
        
        // Status and data display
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
            
            uiState.connectionResults != null -> {
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Connection Results",
                            style = MaterialTheme.typography.titleMedium
                        )
                        val connectionResults = uiState.connectionResults
                        if (connectionResults != null) {
                            connectionResults.forEach { (table, isConnected) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(table)
                                    Text(
                                        if (isConnected) "✅ Connected" else "❌ Failed",
                                        color = if (isConnected) 
                                            MaterialTheme.colorScheme.primary 
                                        else 
                                            MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        
        // Data display
        if (uiState.users.isNotEmpty() || uiState.habits.isNotEmpty() || 
            uiState.appUsage.isNotEmpty() || uiState.blockSchedules.isNotEmpty()) {
            
            Card {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Data Summary",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text("Users: ${uiState.users.size}")
                    Text("Habits: ${uiState.habits.size}")
                    Text("App Usage: ${uiState.appUsage.size}")
                    Text("Block Schedules: ${uiState.blockSchedules.size}")
                }
            }
        }
    }
}

package com.example.keeper.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StaffHomeScreen(role: String) {
    Scaffold(topBar = { TopAppBar(title = { Text("Staff Dashboard") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome, $role!", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { /* navigate to add patient from NavHost */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Add / Edit Patient")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { /* navigate to patient list */ }, modifier = Modifier.fillMaxWidth()) {
                Text("View Patients")
            }
        }
    }
}

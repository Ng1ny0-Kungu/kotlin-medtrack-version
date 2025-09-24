package com.example.keeper.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.keeper.viewmodel.PatientViewModel

@Composable
fun PatientListScreen(viewModel: PatientViewModel = viewModel()) {
    val patients by viewModel.allPatients.collectAsState(initial = emptyList())

    Scaffold(topBar = { TopAppBar(title = { Text("Patients") }) }) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            patients.forEach { patient ->
                Text("${patient.name} - ${patient.phone}")
                Divider()
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}

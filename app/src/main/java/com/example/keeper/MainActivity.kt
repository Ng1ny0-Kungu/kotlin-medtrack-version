package com.example.keeper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.keeper.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KeeperApp()
        }
    }
}

@Composable
fun KeeperApp() {
    val navController: NavHostController = rememberNavController()
    Surface(color = MaterialTheme.colorScheme.background) {
        NavHost(navController = navController, startDestination = "login") {
            composable("login") { LoginScreen(onLoginSuccess = { staff -> navController.navigate("staffHome/${'$'}{staff.role}") }) }
            composable("register") { RegisterStaffScreen(onRegisterSuccess = { navController.popBackStack() }) }
            composable("addPatient") { AddEditPatientScreen(onSave = { navController.popBackStack() }) }
            composable("patients") { PatientListScreen() }
            composable("staffHome/{role}") { backStackEntry ->
                val role = backStackEntry.arguments?.getString("role") ?: "Staff"
                StaffHomeScreen(role)
            }
        }
    }
}

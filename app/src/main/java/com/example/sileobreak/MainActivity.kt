package com.example.sileobreak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sileobreak.navigation.AppNav
import com.example.sileobreak.ui.theme.SileoBreakTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SileoBreakTheme {
                AppNav()
            }
        }
    }
}

@Composable
fun SileoBreakApp() {
    val navController = rememberNavController()
    MaterialTheme {
        NavHost(navController = navController, startDestination = "main") {
            composable("main") { MainScreen(navController::navigate) }
            composable("whitelist") { PlaceholderScreen("Whitelist Screen") }
            composable("settings") { PlaceholderScreen("Settings Screen") }
            composable("dashboard") { PlaceholderScreen("Dashboard Screen") }
            composable("test") { PlaceholderScreen("Test Mode Screen") }
        }
    }
}

@Composable
fun MainScreen(onNavigate: (String) -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "SileoBreak", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(32.dp))

            Button(modifier = Modifier.fillMaxWidth(), onClick = { onNavigate("whitelist") }) {
                Text("Add Whitelist")
            }
            Spacer(modifier = Modifier.height(12.dp))

            Button(modifier = Modifier.fillMaxWidth(), onClick = { onNavigate("settings") }) {
                Text("Settings")
            }
            Spacer(modifier = Modifier.height(12.dp))

            Button(modifier = Modifier.fillMaxWidth(), onClick = { onNavigate("dashboard") }) {
                Text("Dashboard")
            }
            Spacer(modifier = Modifier.height(12.dp))

            Button(modifier = Modifier.fillMaxWidth(), onClick = { onNavigate("test") }) {
                Text("Test Mode")
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = title)
        }
    }
}
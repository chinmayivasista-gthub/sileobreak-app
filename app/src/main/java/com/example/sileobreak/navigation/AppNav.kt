package com.example.sileobreak.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sileobreak.ui.Placeholders

@Composable
fun AppNav(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "dashboard"
    ) {

        composable("dashboard") {
            Placeholders(screenName = "Dashboard")
        }

        composable("whitelist") {
            Placeholders(screenName = "Whitelist")
        }

        composable("settings") {
            Placeholders(screenName = "Settings")
        }

        composable("test") {
            Placeholders(screenName = "Test")
        }
    }
}
class AppNav {
}
package com.rudra.netvisionisp.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : Screen("home", "Home", Icons.Default.Home)
    data object Clients : Screen("clients", "Clients", Icons.Default.Person)
    data object Routers : Screen("routers", "Routers", Icons.Default.Router)
    data object Alerts : Screen("alerts", "Alerts", Icons.Default.Warning)
    data object Profile : Screen("profile", "Profile", Icons.Default.Settings)
}

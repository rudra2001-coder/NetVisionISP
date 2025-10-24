package com.rudra.netvisionisp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rudra.netvisionisp.ui.screens.AlertsScreen
import com.rudra.netvisionisp.ui.screens.ClientsScreen
import com.rudra.netvisionisp.ui.screens.HomeScreen
import com.rudra.netvisionisp.ui.screens.ProfileScreen
import com.rudra.netvisionisp.ui.screens.RoutersScreen
import com.rudra.netvisionisp.ui.screens.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val screens = listOf(Screen.Home, Screen.Clients, Screen.Routers, Screen.Alerts, Screen.Profile)

    if (uiState.showAddDeviceDialog) {
        AddDeviceDialog(
            onDismiss = { viewModel.onEvent(MainEvent.OnDismissAddDeviceDialog) },
            onConfirm = { name, type -> viewModel.onEvent(MainEvent.OnConfirmAddDevice(name, type)) }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ISP Network Monitor", fontWeight = FontWeight.Bold) },
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(uiState.networkStatus, color = uiState.networkStatusColor, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.width(8.dp))
                        IconButton(onClick = { viewModel.onEvent(MainEvent.OnShowNotImplemented) }) {
                            Icon(Icons.Default.Notifications, contentDescription = "Alerts")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SmallFloatingActionButton(onClick = { viewModel.onEvent(MainEvent.OnZoomToHq) }) {
                    Icon(Icons.Default.Place, contentDescription = "HQ")
                }
                SmallFloatingActionButton(onClick = { viewModel.onEvent(MainEvent.OnRefresh) }) {
                    Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                }
                FloatingActionButton(
                    onClick = { viewModel.onEvent(MainEvent.OnAddDevice) },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Device")
                }
            }
        },
        bottomBar = {
            BottomNavigationBar(navController = navController, screens = screens)
        }
    ) { padding ->
        NavHost(navController = navController, startDestination = Screen.Home.route, modifier = Modifier.padding(padding)) {
            composable(Screen.Home.route) { HomeScreen(uiState) }
            composable(Screen.Clients.route) { ClientsScreen() }
            composable(Screen.Routers.route) { 
                RoutersScreen(
                    routers = uiState.routers,
                    onRemoveRouter = { router -> viewModel.onEvent(MainEvent.OnRemoveRouter(router)) } 
                )
            }
            composable(Screen.Alerts.route) { AlertsScreen() }
            composable(Screen.Profile.route) { ProfileScreen() }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavController, screens: List<Screen>) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        screens.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title) },
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

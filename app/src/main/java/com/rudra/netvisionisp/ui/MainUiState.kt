package com.rudra.netvisionisp.ui

import androidx.compose.ui.graphics.Color
import com.rudra.netvisionisp.data.model.Router

data class MainUiState(
    val routerCount: Int = 0,
    val clientCount: Int = 0,
    val downCount: Int = 0,
    val bandwidth: String = "0 Mbps",
    val networkStatus: String = "Unknown",
    val networkStatusColor: Color = Color.Gray,
    val routers: List<Router> = emptyList(),
    val showAddDeviceDialog: Boolean = false
)

package com.rudra.netvisionisp.ui.screens

import androidx.lifecycle.ViewModel
import com.rudra.netvisionisp.data.model.Alert
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class AlertsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(AlertsUiState())
    val uiState: StateFlow<AlertsUiState> = _uiState.asStateFlow()

    init {
        // Fetch alerts from repository in a real app
        val alerts = listOf(
            Alert("1", "Main Router", "Router is offline", "2024-05-23 10:00 AM"),
            Alert("2", "Repeater 1", "High latency detected", "2024-05-23 11:30 AM"),
            Alert("3", "Client 123", "Authentication failed", "2024-05-23 12:00 PM")
        )
        _uiState.value = AlertsUiState(alerts = alerts)
    }
}

data class AlertsUiState(
    val alerts: List<Alert> = emptyList()
)

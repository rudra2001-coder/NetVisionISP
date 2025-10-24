package com.rudra.netvisionisp.ui

import android.app.Application
import android.widget.Toast
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val application: Application) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.OnRefresh -> {
                _uiState.update {
                    it.copy(
                        routerCount = 15,
                        clientCount = 750,
                        downCount = 1,
                        bandwidth = "450 Mbps",
                        networkStatus = "🟢 Stable",
                        networkStatusColor = Color.Green
                    )
                }
                showToast("Map refreshed")
            }

            is MainEvent.OnZoomToHq -> {
                showToast("Zooming to HQ")
            }

            is MainEvent.OnAddDevice -> {
                showToast("Add device feature coming soon")
            }

            is MainEvent.OnShowNotImplemented -> {
                showToast("Feature not implemented yet")
            }
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(application, message, Toast.LENGTH_SHORT).show()
    }
}

sealed interface MainEvent {
    data object OnRefresh : MainEvent
    data object OnZoomToHq : MainEvent
    data object OnAddDevice : MainEvent
    data object OnShowNotImplemented : MainEvent
}

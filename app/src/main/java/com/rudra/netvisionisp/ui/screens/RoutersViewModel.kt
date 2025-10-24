package com.rudra.netvisionisp.ui.screens

import androidx.lifecycle.ViewModel
import com.rudra.netvisionisp.data.model.Router
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RoutersViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(RoutersUiState())
    val uiState: StateFlow<RoutersUiState> = _uiState.asStateFlow()

    init {
        // Fetch routers from repository in a real app
        val routers = listOf(
            Router("1", "Main Router", "Model-X1", "Online"),
            Router("2", "Repeater 1", "Model-R2", "Offline"),
            Router("3", "Office Router", "Model-X2", "Online")
        )
        _uiState.value = RoutersUiState(routers = routers)
    }
}

data class RoutersUiState(
    val routers: List<Router> = emptyList()
)

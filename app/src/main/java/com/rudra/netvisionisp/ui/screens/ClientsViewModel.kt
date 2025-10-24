package com.rudra.netvisionisp.ui.screens

import androidx.lifecycle.ViewModel
import com.rudra.netvisionisp.data.model.Client
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ClientsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(ClientsUiState())
    val uiState: StateFlow<ClientsUiState> = _uiState.asStateFlow()

    init {
        // Fetch clients from repository in a real app
        val clients = listOf(
            Client("1", "John Doe", "50 Mbps", "Active"),
            Client("2", "Jane Smith", "100 Mbps", "Inactive"),
            Client("3", "Peter Jones", "25 Mbps", "Active")
        )
        _uiState.value = ClientsUiState(clients = clients)
    }
}

data class ClientsUiState(
    val clients: List<Client> = emptyList()
)

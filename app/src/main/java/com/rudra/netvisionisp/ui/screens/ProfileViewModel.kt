package com.rudra.netvisionisp.ui.screens

import androidx.lifecycle.ViewModel
import com.rudra.netvisionisp.data.model.Profile
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        // Fetch profile from repository in a real app
        val profile = Profile(
            name = "Rudra Patel",
            email = "rudra@netvision.com",
            company = "NetVision ISP",
            memberSince = "2023"
        )
        _uiState.value = ProfileUiState(profile = profile)
    }
}

data class ProfileUiState(
    val profile: Profile? = null
)

package com.rudra.netvisionisp.ui.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rudra.netvisionisp.domain.model.Link
import com.rudra.netvisionisp.domain.model.Node
import com.rudra.netvisionisp.domain.usecase.GetTopologyUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getTopologyUseCase: GetTopologyUseCase
) : ViewModel() {

    private val _nodes = MutableStateFlow<List<Node>>(emptyList())
    val nodes: StateFlow<List<Node>> = _nodes.asStateFlow()

    private val _links = MutableStateFlow<List<Link>>(emptyList())
    val links: StateFlow<List<Link>> = _links.asStateFlow()

    init {
        getTopologyUseCase.getLocalTopology().onEach { (nodes, links) ->
            _nodes.value = nodes
            _links.value = links
        }.launchIn(viewModelScope)

        viewModelScope.launch {
            getTopologyUseCase.syncTopology()
        }
    }
}

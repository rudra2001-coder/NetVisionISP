package com.rudra.netvisionisp.domain.usecase

import com.rudra.netvisionisp.domain.model.Link
import com.rudra.netvisionisp.domain.model.Node
import com.rudra.netvisionisp.domain.repository.TopologyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTopologyUseCase @Inject constructor(
    private val repository: TopologyRepository
) {
    fun getLocalTopology(): Flow<Pair<List<Node>, List<Link>>> = repository.getLocalTopology()

    suspend fun syncTopology() = repository.syncTopology()
}

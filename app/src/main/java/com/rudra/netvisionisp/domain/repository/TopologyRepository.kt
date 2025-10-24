package com.rudra.netvisionisp.domain.repository

import com.rudra.netvisionisp.domain.model.Link
import com.rudra.netvisionisp.domain.model.Node
import kotlinx.coroutines.flow.Flow

interface TopologyRepository {
    suspend fun syncTopology()
    fun getLocalTopology(): Flow<Pair<List<Node>, List<Link>>>
}

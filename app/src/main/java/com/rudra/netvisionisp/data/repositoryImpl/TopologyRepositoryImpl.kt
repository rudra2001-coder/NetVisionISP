package com.rudra.netvisionisp.data.repositoryImpl

import android.util.Log
import com.rudra.netvisionisp.data.api.LinkDTO
import com.rudra.netvisionisp.data.api.NodeDTO
import com.rudra.netvisionisp.data.api.TopologyResponse
import com.rudra.netvisionisp.data.db.LinkDao
import com.rudra.netvisionisp.data.db.LinkEntity
import com.rudra.netvisionisp.data.db.NodeDao
import com.rudra.netvisionisp.data.db.NodeEntity
import com.rudra.netvisionisp.domain.model.Link
import com.rudra.netvisionisp.domain.model.Node
import com.rudra.netvisionisp.domain.repository.TopologyRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

private const val BASE_URL = "http://192.168.1.100:8080" // Replace with your actual base URL

class TopologyRepositoryImpl @Inject constructor(
    private val client: HttpClient,
    private val nodeDao: NodeDao,
    private val linkDao: LinkDao
) : TopologyRepository {

    override suspend fun syncTopology() {
        try {
            val response = client.get("$BASE_URL/topology").body<TopologyResponse>()
            nodeDao.insertAll(response.nodes.map { it.toEntity() })
            linkDao.insertAll(response.links.map { it.toEntity() })
        } catch (e: Exception) {
            Log.e("TopologyRepository", "Failed to sync topology", e)
        }
    }

    override fun getLocalTopology(): Flow<Pair<List<Node>, List<Link>>> {
        return combine(
            nodeDao.getAll(),
            linkDao.getAll()
        ) { nodes, links ->
            val nodeMap = nodes.associateBy { it.id }
            val mappedNodes = nodes.map { it.toNode() }
            val mappedLinks = links.mapNotNull { linkEntity ->
                val sourceNode = nodeMap[linkEntity.sourceId]
                val targetNode = nodeMap[linkEntity.targetId]
                if (sourceNode != null && targetNode != null) {
                    linkEntity.toLink(sourceNode, targetNode)
                } else {
                    null
                }
            }
            Pair(mappedNodes, mappedLinks)
        }
    }
}

private fun NodeDTO.toEntity(): NodeEntity {
    return NodeEntity(
        id = id,
        name = name,
        ip = ip,
        lat = lat,
        lng = lng,
        type = type,
        status = status
    )
}

private fun LinkDTO.toEntity(): LinkEntity {
    return LinkEntity(
        id = id,
        sourceId = sourceId,
        targetId = targetId,
        bandwidth = bandwidth,
        status = status
    )
}

private fun NodeEntity.toNode(): Node {
    return Node(
        id = id,
        name = name,
        ip = ip,
        lat = lat,
        lng = lng,
        type = type,
        status = status
    )
}

private fun LinkEntity.toLink(sourceNode: NodeEntity, targetNode: NodeEntity): Link {
    return Link(
        id = id,
        sourceId = sourceId,
        targetId = targetId,
        bandwidth = bandwidth,
        status = status,
        sourceLat = sourceNode.lat,
        sourceLng = sourceNode.lng,
        targetLat = targetNode.lat,
        targetLng = targetNode.lng
    )
}

package com.rudra.netvisionisp.data.api

import kotlinx.serialization.Serializable

@Serializable
data class TopologyResponse(
    val nodes: List<NodeDTO>,
    val links: List<LinkDTO>
)

@Serializable
data class NodeDTO(
    val id: String,
    val name: String,
    val ip: String,
    val lat: Double,
    val lng: Double,
    val type: String,
    val status: String
)

@Serializable
data class LinkDTO(
    val id: String,
    val sourceId: String,
    val targetId: String,
    val bandwidth: Int,
    val status: String
)

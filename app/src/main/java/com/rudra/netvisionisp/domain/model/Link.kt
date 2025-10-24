package com.rudra.netvisionisp.domain.model

data class Link(
    val id: String,
    val sourceId: String,
    val targetId: String,
    val bandwidth: Int,
    val status: String,
    val sourceLat: Double,
    val sourceLng: Double,
    val targetLat: Double,
    val targetLng: Double
)

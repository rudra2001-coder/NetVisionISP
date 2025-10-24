package com.rudra.netvisionisp.domain.model

data class Node(
    val id: String,
    val name: String,
    val ip: String,
    val lat: Double,
    val lng: Double,
    val type: String,
    val status: String
)

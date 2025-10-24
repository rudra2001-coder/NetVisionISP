package com.rudra.netvisionisp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "nodes")
data class NodeEntity(
    @PrimaryKey val id: String,
    val name: String,
    val ip: String,
    val lat: Double,
    val lng: Double,
    val type: String,
    val status: String
)

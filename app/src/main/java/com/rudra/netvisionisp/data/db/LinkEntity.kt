package com.rudra.netvisionisp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "links")
data class LinkEntity(
    @PrimaryKey val id: String,
    val sourceId: String,
    val targetId: String,
    val bandwidth: Int,
    val status: String
)

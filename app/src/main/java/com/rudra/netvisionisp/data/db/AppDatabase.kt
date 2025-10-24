package com.rudra.netvisionisp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [NodeEntity::class, LinkEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun nodeDao(): NodeDao
    abstract fun linkDao(): LinkDao
}

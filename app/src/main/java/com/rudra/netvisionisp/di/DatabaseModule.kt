package com.rudra.netvisionisp.di

import android.content.Context
import androidx.room.Room
import com.rudra.netvisionisp.data.db.AppDatabase
import com.rudra.netvisionisp.data.db.LinkDao
import com.rudra.netvisionisp.data.db.NodeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "netvision.db"
        ).build()
    }

    @Provides
    fun provideNodeDao(appDatabase: AppDatabase): NodeDao {
        return appDatabase.nodeDao()
    }

    @Provides
    fun provideLinkDao(appDatabase: AppDatabase): LinkDao {
        return appDatabase.linkDao()
    }
}

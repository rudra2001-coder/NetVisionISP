package com.rudra.netvisionisp.di

import com.rudra.netvisionisp.data.db.LinkDao
import com.rudra.netvisionisp.data.db.NodeDao
import com.rudra.netvisionisp.data.repositoryImpl.TopologyRepositoryImpl
import com.rudra.netvisionisp.domain.repository.TopologyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideTopologyRepository(
        client: HttpClient,
        nodeDao: NodeDao,
        linkDao: LinkDao
    ): TopologyRepository {
        return TopologyRepositoryImpl(client, nodeDao, linkDao)
    }
}

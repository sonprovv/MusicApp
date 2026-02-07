package com.client.learnjetpack.domain.repository

import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Cate
import com.client.learnjetpack.domain.model.Collection
import com.client.learnjetpack.domain.model.Song

interface MusicRepository {
    suspend fun getCollectionList(timestamp: Long): Resource<List<Collection>>

    suspend fun getCateList(timestamp: Long): Resource<List<Cate>>

    suspend fun getSongInfo(timestamp: Long, songId: Long) : Resource<Song>
}

package com.client.learnjetpack.data.repository

import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.data.mapper.toDomain
import com.client.learnjetpack.data.remote.ApiService
import com.client.learnjetpack.domain.model.Cate
import com.client.learnjetpack.domain.model.Collection
import com.client.learnjetpack.domain.model.Song
import com.client.learnjetpack.domain.repository.MusicRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : MusicRepository {
    override suspend fun getCollectionList(timestamp: Long): Resource<List<Collection>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getCollectionList(timestamp)
                val data = response.data.map { it.toDomain() }
                Resource.Success(data)
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Unknown error")
            }
        }
    }

    override suspend fun getCateList(timestamp: Long): Resource<List<Cate>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getCateList(timestamp)
                val data = response.data.map { it.toDomain() }
                Resource.Success(data)
                } catch (e: Exception) {
                Resource.Error(e.message ?: "Unknown error")
            }
        }
    }

    override suspend fun getSongInfo(
        timestamp: Long,
        songId: Long
    ): Resource<Song> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getSongInfo(songId = songId, timestamp = timestamp)
                val data = response.songInfo.toDomain()
                Resource.Success(data)
            }
            catch (e : Exception) {
                Resource.Error(e.message ?: "Unknown error")
            }
        }
    }


}

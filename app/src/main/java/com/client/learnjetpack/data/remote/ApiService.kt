package com.client.learnjetpack.data.remote

import com.client.learnjetpack.data.remote.dto.CateListResponse
import com.client.learnjetpack.data.remote.dto.CollectionListResponse
import com.client.learnjetpack.data.remote.dto.SongInfoResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiService {
    @GET("personal/collection-list")
    suspend fun getCollectionList(
        @Query("timestamp") timestamp: Long
    ): CollectionListResponse

    @GET("new/cate-list")
    suspend fun getCateList(
        @Query("timestamp") timestamp: Long
    ): CateListResponse


    @GET("song/info")
    suspend fun getSongInfo(
        @Query("songId") songId: Long,
        @Query("timestamp") timestamp: Long
    ): SongInfoResponse
}

package com.client.learnjetpack.data.remote.dto

data class CateListResponse(
    val data: List<CateMusicDto> = emptyList()
)


data class CateMusicDto(
    val id: Long,
    val cateName: String,
    val items: List<CateMusicItemDto> = emptyList()
)

data class CateMusicItemDto(
    val id: Long,
    val songName: String,
    val avatar: String,
    val itemType: String,
    val isLike: Int
)

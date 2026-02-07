package com.client.learnjetpack.data.remote.dto

data class CollectionListResponse(
    val data: List<CollectionDto> = emptyList()
)

data class CollectionDto(
    val collectionId: Int,
    val collectionName: String,
    val items: List<CollectionItemDto> = emptyList()
)

data class CollectionItemDto(
    val id: Long,
    val itemName: String,
    val avatar: String,
    val itemType: String,
    val isLike: Int
)

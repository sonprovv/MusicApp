package com.client.learnjetpack.domain.model

data class Collection(
    val id: Int,
    val name: String,
    val items: List<CollectionItem>
)

data class CollectionItem(
    val id: Long,
    val name: String,
    val avatar: String,
    val type: String,
    val isLike: Int
)

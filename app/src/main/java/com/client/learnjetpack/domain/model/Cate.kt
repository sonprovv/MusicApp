package com.client.learnjetpack.domain.model

data class Cate(
    val id: Long,
    val cateName : String,
    val items: List<CateItem>
)

data class CateItem(
    val id: Long,
    val songName: String,
    val avatar: String,
    val isLike: Int
)

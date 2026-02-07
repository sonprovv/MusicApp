package com.client.learnjetpack.data.mapper

import com.client.learnjetpack.data.remote.dto.CateMusicDto
import com.client.learnjetpack.data.remote.dto.CateMusicItemDto
import com.client.learnjetpack.domain.model.Cate
import com.client.learnjetpack.domain.model.CateItem

fun CateMusicDto.toDomain() : Cate {
    return Cate(
        id = id,
        cateName = cateName,
        items = items.map{it.toDomain()}
    )
}

fun CateMusicItemDto.toDomain() : CateItem {
    return CateItem(
        id = id,
        avatar = avatar,
        songName = songName,
        isLike = isLike
    )
}
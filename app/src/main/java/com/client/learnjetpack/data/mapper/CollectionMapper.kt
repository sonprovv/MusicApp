package com.client.learnjetpack.data.mapper

import com.client.learnjetpack.data.remote.dto.CollectionDto
import com.client.learnjetpack.data.remote.dto.CollectionItemDto
import com.client.learnjetpack.domain.model.Collection
import com.client.learnjetpack.domain.model.CollectionItem

fun CollectionDto.toDomain(): Collection {
    return Collection(
        id = collectionId,
        name = collectionName,
        items = items.map { it.toDomain() }
    )
}

fun CollectionItemDto.toDomain(): CollectionItem {
    return CollectionItem(
        id = id,
        name = itemName,
        avatar = avatar,
        type = itemType,
        isLike = isLike
    )
}

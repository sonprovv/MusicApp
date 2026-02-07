package com.client.learnjetpack.domain.usecase

import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Collection
import com.client.learnjetpack.domain.repository.MusicRepository
import javax.inject.Inject

class GetCollectionListUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(timestamp: Long): Resource<List<Collection>> {
        return repository.getCollectionList(timestamp)
    }
}

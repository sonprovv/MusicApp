package com.client.learnjetpack.domain.usecase

import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Cate
import com.client.learnjetpack.domain.repository.MusicRepository
import javax.inject.Inject

class GetCateListUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(timestamp: Long): Resource<List<Cate>> {
        return repository.getCateList(timestamp)
    }
}
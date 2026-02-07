package com.client.learnjetpack.domain.usecase

import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Song
import com.client.learnjetpack.domain.repository.MusicRepository
import jakarta.inject.Inject

class GetSongInfoUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(timestamp: Long, songId: Long): Resource<Song> {
        return repository.getSongInfo(
            timestamp = timestamp,
            songId = songId
        )
    }
}

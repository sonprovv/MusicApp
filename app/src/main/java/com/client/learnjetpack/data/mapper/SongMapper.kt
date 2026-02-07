package com.client.learnjetpack.data.mapper

import com.client.learnjetpack.data.remote.dto.SongInfoDto
import com.client.learnjetpack.domain.model.Song

fun SongInfoDto.toDomain(): Song {
    return Song(
            id = id,
            countryCode = countryCode,
            songName = songName,
            avatar = avatar,
            banner = banner,
            mediaPath = mediaPath,
            lyric = lyric,
            bitRate = bitRate,
            duration = duration,
            isDownload = isDownload,
            totalListens = totalListens,
            totalDownload = totalDownload,
            totalLiked = totalLiked,
            totalShared = totalShared,
            totalComment = totalComment,
            userId = userId,
            countryName = countryName,
            countryNameVn = countryNameVn,
            countryNameEn = countryNameEn,
            hasLyric = hasLyric,
            isLike = isLike,
            author = author,
            numberOfArtists = numberOfArtists,
            categories = categories,
            link = link
        )

}
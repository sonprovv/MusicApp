package com.client.learnjetpack.domain.model

import com.client.learnjetpack.data.remote.dto.AuthSongInfo
import com.client.learnjetpack.data.remote.dto.CategorySongInfo

data class Song(
    val id : Long,
    val countryCode : String,
    val songName : String,
    val avatar : String,
    val banner : String ?= null,
    val mediaPath : String,
    val lyric : String ?= null,
    val bitRate : Int,
    val duration: Int,
    val isDownload: Int,
    val totalListens: Int,
    val totalDownload: Int,
    val totalLiked: Int,
    val totalShared: Int,
    val totalComment: Int,
    val userId: String,
    val countryName: String,
    val countryNameVn: String,
    val countryNameEn: String,
    val hasLyric : Boolean,
    val isLike: Int,
    val author: AuthSongInfo,
    val numberOfArtists: Int,
    val categories: List<CategorySongInfo> ?= null,
    val link: String
)


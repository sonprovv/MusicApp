package com.client.learnjetpack.data.remote.dto

data class SongInfoResponse(
    val songInfo : SongInfoDto
)

data class SongInfoDto(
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

data class AuthSongInfo(
    val id: String,
    val aliasName: String,
    val realName: String,
    val isLike: Int
)


data class CategorySongInfo(
    val id: String,
    val cateName: String
)

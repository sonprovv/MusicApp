package com.client.learnjetpack.common

import com.client.learnjetpack.R
import com.client.learnjetpack.navigation.NavItem

object Constants {
    const val BASE_URL = "https://kakoakmusic.tls.tl/umusic-service/v1/"
    val BottomNavItems = listOf(
        NavItem(
            label = "Cá nhân",
            icon = R.drawable.ic_user,
            route = "user"
        ),
        NavItem(
            label = "Nhạc mới",
            icon = R.drawable.ic_music,
            route = "new_music"
        ),
        NavItem(
            label = "Xếp hạng",
            icon =  R.drawable.ic_ranking,
            route = "ranking"
        ),
        NavItem(
            label = "Thể loại",
            icon = R.drawable.ic_genre,
            route = "genre"
        )

    )
}
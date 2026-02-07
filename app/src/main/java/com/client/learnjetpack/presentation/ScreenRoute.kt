package com.client.learnjetpack.presentation

sealed class ScreenRoute(val route: String) {
    data object Splash : ScreenRoute("splash")
    data object Main : ScreenRoute("main")

    data object PlayMusic : ScreenRoute("playMusic/{songId}") {
        fun createRoute(songId: Long): String = "playMusic/$songId"
    }
}

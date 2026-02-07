package com.client.learnjetpack.navigation

data class NavItem (
    val label: String,
    val icon: Int,
    val hasNews: Boolean = false,
    val badgeCount: Int = 0,
    val route: String,
)

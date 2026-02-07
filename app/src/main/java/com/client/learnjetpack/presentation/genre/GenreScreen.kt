package com.client.learnjetpack.presentation.genre

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.client.learnjetpack.presentation.components.HeaderUser

@Composable
fun GenreScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        HeaderUser()
        ContentGenre()
    }
}

@Composable
fun ContentGenre() {
    Box(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Genre Screen", color = Color.Black)
    }
}
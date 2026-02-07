package com.client.learnjetpack.presentation.musicdetail

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.client.learnjetpack.presentation.playmusic.PlayMusicScreen
import com.client.learnjetpack.presentation.components.ErrorView
import com.client.learnjetpack.presentation.components.LoadingView

@Composable
fun MusicDetailScreen(
    songId: Long,
    onBack: () -> Unit,
    viewModel: MusicDetailViewModel = hiltViewModel()
) {
    val pagerState = rememberPagerState(
        initialPage = 1,
        pageCount = { 3 }
    )

    val uiState by viewModel.uiState.collectAsState()

    when {
        uiState.isLoading -> {
            LoadingView()
        }

        uiState.error != null -> {
            ErrorView(uiState.error!!)
        }

        uiState.song != null -> {
            val songData = uiState.song!!
            Log.d("MusicDetailScreen", "Song data: $songData")

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                TopBar(
                    songId = songId,
                    onBack = onBack
                )

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    when (page) {
                        0 -> SimilarMusicScreen(songId = songId)
                        1 -> PlayMusicScreen(songData = songData)
                        2 -> LyricScreen(songId = songId)
                    }
                }
            }
        }

        else -> {
            LoadingView()
        }
    }
}

@Composable
private fun TopBar(
    songId: Long,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(
            text = "Back",
            modifier = Modifier
                .align(Alignment.CenterStart)
                .clickable { onBack() }
        )
        Text(
            text = "Playing: $songId",
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun SimilarMusicScreen(songId: Long) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Nhac tuong tu - songId: $songId")
    }
}



@Composable
private fun LyricScreen(songId: Long) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Lyric - songId: $songId")
    }
}

package com.client.learnjetpack.presentation.newmusic

import android.content.ContentValues.TAG
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.client.learnjetpack.R
import com.client.learnjetpack.domain.model.Cate
import com.client.learnjetpack.domain.model.CateItem
import com.client.learnjetpack.presentation.components.ErrorView
import com.client.learnjetpack.presentation.components.HeaderUser
import com.client.learnjetpack.presentation.components.LoadingView

@Composable
fun NewMusicScreen(
    onNavigateToPlay: (Long) -> Unit,
    viewModel: NewMusicViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(uiState.navigateToSongId) {
        val songId = uiState.navigateToSongId
        if (songId != null) {
            onNavigateToPlay(songId)
            viewModel.onNavigated()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        HeaderUser()

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            item {
                ContentNewMusic()
            }

            when {
                uiState.isLoading -> {
                    item { LoadingView() }
                    Log.d(TAG, "NewMusicScreen: Loading")
                }

                uiState.error != null -> {
                    item { ErrorView(uiState.error!!) }
                    Log.d(TAG, "NewMusicScreen: ${uiState.error}")
                }

                else -> {
                    itemsIndexed(
                        items = uiState.cate,
                        key = { index, cate ->
                            "${cate.id}_$index"
                        }
                    ) { _, cate ->
                        ItemNewGenre(
                            cate = cate,
                            onItemClick = { item ->
                                viewModel.requestPlaySong(item.id)
                            }
                        )
                    }

                }

            }
        }

        if (uiState.isSongLoading) {
            LoadingView()
        }

        if (uiState.songError != null) {
            ErrorView(uiState.songError!!)
        }

    }
}

@Composable
fun ContentNewMusic() {

}

@Composable
private fun ItemNewGenre(
    cate: Cate,
    onItemClick: (CateItem) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        ItemTitleGenre(cate.cateName)
        ItemNewMusic(
            items = cate.items,
            onItemClick = onItemClick
        )
    }
}

@Composable
private fun ItemTitleGenre(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(start = 16.dp, top = 16.dp),
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    )
}

@Composable
private fun ItemNewMusic(
    items: List<CateItem>,
    onItemClick: (CateItem) -> Unit
) {
    Column(
        modifier = Modifier.padding(top = 12.dp, start = 16.dp, end = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),

    ) {
        items.forEach {
            ItemImageCard(
                item = it,
                onClick = onItemClick
            )
        }
    }
}

@Composable
private fun ItemImageCard(
    item: CateItem,
    onClick: (CateItem) -> Unit
) {
    Row(
        modifier = Modifier
            .clickable { onClick(item) },
        verticalAlignment = CenterVertically
    ) {
        Card(
            modifier = Modifier
                .height(52.dp)
                .width(52.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            AsyncImage(
                model = item.avatar,
                contentScale = ContentScale.Crop,
                contentDescription = null,
                placeholder = painterResource(R.drawable.podcast),
                error = painterResource(R.drawable.podcast)
            )
        }
        Text(
            text = item.songName,
            modifier = Modifier.padding(start = 8.dp),
            color = Color.Black,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontSize = 16.sp
        )
    }

}

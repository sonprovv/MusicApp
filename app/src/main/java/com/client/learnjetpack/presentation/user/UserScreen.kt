package com.client.learnjetpack.presentation.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.client.learnjetpack.R
import com.client.learnjetpack.domain.model.Collection
import com.client.learnjetpack.domain.model.CollectionItem
import com.client.learnjetpack.presentation.components.ErrorView
import com.client.learnjetpack.presentation.components.HeaderUser
import com.client.learnjetpack.presentation.components.LoadingView
import com.client.learnjetpack.presentation.components.SearchBar

/* =========================
   SCREEN
   ========================= */

@Composable
fun UserScreen(
    viewModel: UserViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    Box(modifier = Modifier.fillMaxSize()) {
        HeaderUser()

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            item {
                ContentUser()
            }

            when {
                uiState.isLoading -> {
                    item { LoadingView() }
                }

                uiState.error != null -> {
                    item { ErrorView(uiState.error!!) }
                }

                else -> {
                    items(
                        items = uiState.collections,
                        key = { it.id }
                    ) { collection ->
                        CollectionSection(collection)
                    }
                }
            }
        }
    }
}



/* =========================
   CONTENT USER
   ========================= */

@Composable
fun ContentUser() {
    Column(modifier = Modifier.padding(16.dp)) {
        SearchBar()
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Library",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        LibraryContent()
    }
}

/* =========================
   LIBRARY
   ========================= */

data class LibItem(val icon: Int, val title: String)

@Composable
fun LibraryContent() {

    val items = remember {
        listOf(
            LibItem(R.drawable.song, "Song"),
            LibItem(R.drawable.album, "Album"),
            LibItem(R.drawable.playlist, "PlayList"),
            LibItem(R.drawable.podcast, "Podcast")
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach {
                    LibraryItem(it, Modifier.weight(1f))
                }
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun LibraryItem(item: LibItem, modifier: Modifier) {
    Box(
        modifier = modifier
            .background(Color(0xFFF4F4F4), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Column {
            Image(
                painter = painterResource(item.icon),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = item.title, fontSize = 16.sp, color = Color.Black)
        }
    }
}

/* =========================
   COLLECTION
   ========================= */

@Composable
fun CollectionSection(collection: Collection) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        CollectionHeader(collection.name)
        CollectionRow(collection.items)
    }
}

@Composable
private fun CollectionHeader(title: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowRight,
            contentDescription = null,
            tint = Color.Gray
        )
    }
}

@Composable
private fun CollectionRow(items: List<CollectionItem>) {

    val rowState: LazyListState = rememberLazyListState()

    LazyRow(
        state = rowState,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(top = 12.dp, end = 8.dp)
    ) {
        items(
            items = items,
            key = { it.id }
        ) { item ->
            CollectionItemCard(item)
        }
    }
}

/* =========================
   COLLECTION ITEM
   ========================= */

@Composable
fun CollectionItemCard(item: CollectionItem) {
    Column(modifier = Modifier.width(140.dp)) {

        Box(
            modifier = Modifier
                .height(140.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
        ) {
            AsyncImage(
                model = item.avatar,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                placeholder = painterResource(R.drawable.podcast),
                error = painterResource(R.drawable.podcast)
            )

            PlayButton(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
            )
        }

        Text(
            text = item.name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 8.dp),
            color = Color.Black
        )
    }
}

@Composable
private fun PlayButton(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(28.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.9f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            Color.Black
        )
    }
}


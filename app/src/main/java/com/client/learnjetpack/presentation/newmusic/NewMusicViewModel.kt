package com.client.learnjetpack.presentation.newmusic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Cate
import com.client.learnjetpack.domain.usecase.GetSongInfoUseCase
import com.client.learnjetpack.domain.usecase.GetCateListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NewMusicUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val cate: List<Cate> = emptyList(),
    val isSongLoading: Boolean = false,
    val songError: String? = null,
    val navigateToSongId: Long? = null
)

@HiltViewModel
class NewMusicViewModel @Inject constructor(
    private val getCateListUseCase: GetCateListUseCase,
    private val getSongInfoUseCase: GetSongInfoUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(NewMusicUiState(isLoading = true))
    val uiState : StateFlow<NewMusicUiState> = _uiState.asStateFlow()

    init {
        loadNewMusic()
    }

    private fun loadNewMusic() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val result = getCateListUseCase(System.currentTimeMillis())
            when(result) {
                is Resource.Success -> {
                    _uiState.value = NewMusicUiState(
                        isLoading = false,
                        cate = result.data ?: emptyList()
                    )
                }
                is Resource.Error -> {
                    _uiState.value = NewMusicUiState(
                        isLoading = false,
                        error = result.message ?: "Error"
                    )
                }
                is Resource.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }

    fun requestPlaySong(songId: Long) {
        if (_uiState.value.isSongLoading) return
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isSongLoading = true,
                songError = null,
                navigateToSongId = null
            )
            val result = getSongInfoUseCase(
                timestamp = System.currentTimeMillis(),
                songId = songId
            )
            when (result) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isSongLoading = false,
                        navigateToSongId = songId
                    )
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isSongLoading = false,
                        songError = result.message ?: "Error"
                    )
                }
                is Resource.Loading -> {
                    _uiState.value = _uiState.value.copy(isSongLoading = true)
                }
            }
        }
    }

    fun onNavigated() {
        _uiState.value = _uiState.value.copy(navigateToSongId = null)
    }

}

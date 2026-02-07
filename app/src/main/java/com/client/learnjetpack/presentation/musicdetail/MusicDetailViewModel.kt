package com.client.learnjetpack.presentation.musicdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Song
import com.client.learnjetpack.domain.usecase.GetSongInfoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SongUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val song: Song? = null
)

@HiltViewModel
class MusicDetailViewModel @Inject constructor(
    private val getSongInfoUseCase: GetSongInfoUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel(){
    private val _uiState = MutableStateFlow(SongUiState(isLoading = true))
    val uiState: StateFlow<SongUiState> = _uiState.asStateFlow()
    val songId = savedStateHandle.get<Long>("songId") ?: 0L

    init {
        loadSongInfo(songId)
    }

    private fun loadSongInfo(songId : Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val result = getSongInfoUseCase(
                timestamp = System.currentTimeMillis(),
                songId = songId
            )
            when (result) {
                is Resource.Success -> {
                    _uiState.value = SongUiState(
                        isLoading = false,
                        song = result.data
                    )
                }
                is Resource.Error -> {
                    _uiState.value = SongUiState(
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

}
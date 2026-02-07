package com.client.learnjetpack.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.client.learnjetpack.common.Resource
import com.client.learnjetpack.domain.model.Collection
import com.client.learnjetpack.domain.usecase.GetCollectionListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val collections: List<Collection> = emptyList()
)

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getCollectionListUseCase: GetCollectionListUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserUiState(isLoading = true))
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    init {
        loadCollections()
    }

    private fun loadCollections() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            when (val result = getCollectionListUseCase(System.currentTimeMillis())) {
                is Resource.Success -> {
                    _uiState.value = UserUiState(
                        isLoading = false,
                        collections = result.data ?: emptyList()
                    )
                }
                is Resource.Error -> {
                    _uiState.value = UserUiState(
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

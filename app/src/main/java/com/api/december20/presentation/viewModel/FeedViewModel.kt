package com.api.december20.presentation.viewModel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.domain.useCase.FeedUseCase
import com.api.december20.presentation.FeedIntent
import com.api.december20.presentation.FeedUiStates
import com.api.december20.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val feedUseCase: FeedUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {


    private val _feedList = MutableStateFlow(FeedUiStates(isLoading = true))
    val feedList = _feedList.asStateFlow()
    val _feedCout = savedStateHandle.getMutableStateFlow<List<FeedResponseModel.Result>>(
        key = "feed_list",
        initialValue = emptyList()
    )
    val feedCount = _feedCout.asStateFlow()
    fun feedDataUpdate(list: List<FeedResponseModel.Result>) {
        _feedCout.value = list
    }

    init {
        feedIntent(FeedIntent.LoadFeed)
    }

    fun feedIntent(intent: FeedIntent) {
        when (intent) {
            is FeedIntent.LoadFeed -> {
                characterApiCall()
            }

            is FeedIntent.ReLoadFeed -> {
                characterApiCall()
            }
        }
    }


    private fun characterApiCall() {
        viewModelScope.launch {
            feedUseCase.invokeFeed().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _feedList.update {
                            it.copy(
                                isLoading = true,
                                data = FeedResponseModel(),
                                errorMessage = ""
                            )
                        }
                    }

                    is Resource.Success -> {
                        feedDataUpdate(result.data.results)
                        _feedList.update {
                            it.copy(
                                isLoading = false,
                                data = result.data,
                                errorMessage = ""
                            )
                        }
                    }

                    is Resource.Error -> {
                        _feedList.update {
                            it.copy(
                                isLoading = false,
                                data = FeedResponseModel(),
                                errorMessage = result.exception
                            )
                        }

                    }
                }
            }
        }
    }

}
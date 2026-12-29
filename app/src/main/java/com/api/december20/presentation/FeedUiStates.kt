package com.api.december20.presentation

import com.api.december20.domain.model.FeedResponseModel

data class FeedUiStates(
    val isLoading: Boolean = false,
    val data: FeedResponseModel = FeedResponseModel(),
    val errorMessage: String = ""
)

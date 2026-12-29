package com.api.december20.presentation

sealed class FeedIntent {
    data object LoadFeed: FeedIntent()
    data object ReLoadFeed: FeedIntent()
}
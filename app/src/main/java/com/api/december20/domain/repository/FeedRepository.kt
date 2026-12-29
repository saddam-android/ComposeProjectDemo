package com.api.december20.domain.repository

import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.utils.Resource
import kotlinx.coroutines.flow.Flow

interface  FeedRepository {
    fun fetchFeed(): Flow<Resource<FeedResponseModel>>
}
package com.api.december20.domain.useCase

import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.domain.repository.FeedRepository
import com.api.december20.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FeedUseCase @Inject constructor(private val feedRepository: FeedRepository) {
    fun invokeFeed(): Flow<Resource<FeedResponseModel>>{
        return feedRepository.fetchFeed()
    }
}
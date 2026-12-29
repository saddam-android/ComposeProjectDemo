package com.api.december20.data.repositoryImpl

import coil3.network.HttpException
import com.api.december20.data.remote.ApiEndPoint
import com.api.december20.data.model.toDomain
import com.api.december20.di.network.HomeFeedApi
import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.domain.repository.FeedRepository
import com.api.december20.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okio.IOException
import javax.inject.Inject

class FeedRepositoryImpl @Inject constructor(@param:HomeFeedApi private val apiEndPoint: ApiEndPoint): FeedRepository {
    override fun fetchFeed(): Flow<Resource<FeedResponseModel>> = flow<Resource<FeedResponseModel>> {
        emit(Resource.Loading)
        val result = apiEndPoint.characterData()
        if (result.isSuccessful){
            result.body()?.let {dto-> emit(Resource.Success(dto.toDomain())) }
        }else{
            emit(Resource.Error(result.message()))
        }
    }.catch { e->
        val errorMessage = when(e){
            is IOException -> "Please check internet connection...."
            is HttpException -> "Something is wrong from server... "
            else -> e.message?:"Something is wrong..."
        }
        emit(Resource.Error(errorMessage))
    }.flowOn(Dispatchers.IO)
}
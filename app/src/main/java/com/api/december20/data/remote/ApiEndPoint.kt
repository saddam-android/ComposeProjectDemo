package com.api.december20.data.remote

import com.api.december20.data.model.FeedResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface ApiEndPoint {
    @GET("character")
    suspend fun characterData(): Response<FeedResponseDto>
}
package com.example.skynews.domain

import com.example.skynews.data.api.SkyNewsDataSource
import com.example.skynews.data.api.dto.RssFeedResponse
import com.example.skynews.util.ApiResult
import javax.inject.Inject

class GetSkyNewsFeedUseCase @Inject constructor(private val  skyNewsDataSource: SkyNewsDataSource) {
    suspend fun invoke() : ApiResult<RssFeedResponse?>{
         try {
              val response = skyNewsDataSource.getSkyNewsFeeds()
             return if(response.isSuccessful) {
                 ApiResult.Success(response.body())

             } else {
                 ApiResult.Failure(response.message())
             }
         }
         catch (e: Exception)
         {
             return ApiResult.Failure(e.message)
         }

    }
}
package com.example.skynews.data.api

import com.example.skynews.data.api.dto.RssFeedResponse
import retrofit2.Response
import javax.inject.Inject

class SkyNewsDataSourceImpl @Inject constructor(private val api: SkyNewsApi): SkyNewsDataSource {
    override suspend fun getSkyNewsFeeds(): Response<RssFeedResponse?> {
        return api.getSkyNewsFeed()
    }
}
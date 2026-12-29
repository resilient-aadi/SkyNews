package com.example.skynews.data.api

import com.example.skynews.data.api.dto.RssFeedResponse
import retrofit2.Response

interface SkyNewsDataSource {
     suspend fun getSkyNewsFeeds(): Response<RssFeedResponse?>

 }

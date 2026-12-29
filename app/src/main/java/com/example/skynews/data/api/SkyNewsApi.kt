package com.example.skynews.data.api

import com.example.skynews.data.api.dto.RssFeedResponse
import retrofit2.Response
import retrofit2.http.GET

interface SkyNewsApi {

    @GET("feeds/rss/uk.xml")
    suspend fun getSkyNewsFeed(): Response<RssFeedResponse?>



}
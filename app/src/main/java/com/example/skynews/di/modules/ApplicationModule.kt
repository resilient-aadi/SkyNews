package com.example.skynews.di.modules

import android.content.Context
import com.example.skynews.MyApplication
import com.example.skynews.data.api.SkyNewsApi
import com.example.skynews.data.api.SkyNewsDataSource
import com.example.skynews.data.api.SkyNewsDataSourceImpl
import com.example.skynews.di.ApplicationContext
import com.example.skynews.di.BaseUrl
import com.example.skynews.util.XmlConverterFactory
import com.example.skynews.util.skyXml
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.jaxb.JaxbConverterFactory

@Module
class ApplicationModule(private val application: MyApplication) {

    @ApplicationContext
    @Provides
    fun provideApplication(): Context = application

    @BaseUrl
    @Provides
    fun getBaseUrl(): String = "https://feeds.skynews.com/"


    @Provides
    fun provideRetrofit(
        @BaseUrl baseUrl: String
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(XmlConverterFactory(skyXml))
            .build()
    }


    @Provides
    fun provideNetworkService(
        retrofit: Retrofit
    ): SkyNewsApi {
        return retrofit.create(SkyNewsApi::class.java)
    }


    @Provides
    fun provideDataSource(
        impl: SkyNewsDataSourceImpl
    ): SkyNewsDataSource {
        return impl
    }

}
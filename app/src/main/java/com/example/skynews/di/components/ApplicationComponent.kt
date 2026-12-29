package com.example.skynews.di.components

import com.example.skynews.MyApplication
import com.example.skynews.data.api.SkyNewsDataSource
import com.example.skynews.di.modules.ApplicationModule
import dagger.Component
import dagger.Provides
import jakarta.inject.Singleton


@Component(modules = [ApplicationModule::class])
@Singleton
interface ApplicationComponent {
    fun inject(application: MyApplication)
    fun provideDataSource(): SkyNewsDataSource
}
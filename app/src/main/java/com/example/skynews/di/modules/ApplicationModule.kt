package com.example.skynews.di.modules

import android.content.Context
import com.example.skynews.MyApplication
import com.example.skynews.di.ApplicationContext
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class ApplicationModule(private val application: MyApplication) {

    @ApplicationContext
    @Provides
    fun provideApplication(): Context = application

}
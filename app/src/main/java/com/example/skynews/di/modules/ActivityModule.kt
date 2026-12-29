package com.example.skynews.di.modules

import android.content.Context
import com.example.skynews.di.ActivityContext
import com.example.skynews.ui.MainActivity
import dagger.Module
import dagger.Provides


@Module
class ActivityModule(private val activity: MainActivity) {


    @ActivityContext
    @Provides
    fun provideActivityContext(): Context = activity



}
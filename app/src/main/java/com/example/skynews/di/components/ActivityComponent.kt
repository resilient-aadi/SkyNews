package com.example.skynews.di.components

import com.example.skynews.di.modules.ActivityModule
import com.example.skynews.ui.MainActivity
import dagger.Component


@Component(modules = [ActivityModule::class])
interface ActivityComponent {
    fun inject(activity: MainActivity)
}
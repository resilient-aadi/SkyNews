package com.example.skynews.di.components

import com.example.skynews.di.ActivityScope
import com.example.skynews.di.modules.ActivityModule
import com.example.skynews.ui.MainActivity
import dagger.Component
import javax.inject.Singleton

@ActivityScope
@Component(modules = [ActivityModule::class], dependencies = [ApplicationComponent::class])
interface ActivityComponent {
    fun inject(activity: MainActivity)
}
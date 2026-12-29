package com.example.skynews

import android.app.Application
import com.example.skynews.di.components.ApplicationComponent
import com.example.skynews.di.components.DaggerApplicationComponent
import com.example.skynews.di.modules.ApplicationModule
import javax.inject.Inject

class MyApplication: Application() {

    @Inject
    lateinit var applicationComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()
        injectDependencies()
    }

    private fun injectDependencies() {

        applicationComponent = DaggerApplicationComponent.builder().applicationModule(
            ApplicationModule
                (this)
        ).build()
        applicationComponent.inject(this)
    }
}
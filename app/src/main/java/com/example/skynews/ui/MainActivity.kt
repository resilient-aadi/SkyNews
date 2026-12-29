package com.example.skynews.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.skynews.MyApplication
import com.example.skynews.di.components.ActivityComponent
import com.example.skynews.di.components.DaggerActivityComponent
import com.example.skynews.di.modules.ActivityModule
import javax.inject.Inject

class MainActivity: AppCompatActivity() {

    @Inject
    lateinit var activityComponent: ActivityComponent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        injectDependencies()

    }
    private fun injectDependencies()
    {
        activityComponent = DaggerActivityComponent.builder().activityModule(ActivityModule(this)).build()
    }
}
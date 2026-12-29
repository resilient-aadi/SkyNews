package com.example.skynews.di.modules

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.skynews.di.ActivityContext
import com.example.skynews.di.ActivityScope
import com.example.skynews.domain.GetSkyNewsFeedUseCase
import com.example.skynews.ui.MainActivity
import com.example.skynews.ui.SkyNewsViewModel
import dagger.Module
import dagger.Provides
import javax.inject.Singleton
import kotlin.collections.get
import kotlin.reflect.KClass


@Module
class ActivityModule(private val activity: MainActivity) {


    @ActivityContext
    @Provides
    fun provideActivityContext(): Context = activity



    @Provides
    fun provideSkyNewsViewModel(getSkyNewsFeedUseCase: GetSkyNewsFeedUseCase): SkyNewsViewModel {
        return ViewModelProvider(
            activity,
            ViewModelProviderFactory(SkyNewsViewModel::class) {
                SkyNewsViewModel(getSkyNewsFeedUseCase)
            })[ SkyNewsViewModel::class.java]
    }

}

@ActivityScope
class ViewModelProviderFactory<T : ViewModel>(
    private val kClass: KClass<T>,
    private val creator: () -> T
) : ViewModelProvider.NewInstanceFactory() {

    @Suppress("UNCHECKED_CAST")
    @Throws(IllegalArgumentException::class)
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(kClass.java)) return creator() as T
        throw IllegalArgumentException("Unknown class name")
    }
}
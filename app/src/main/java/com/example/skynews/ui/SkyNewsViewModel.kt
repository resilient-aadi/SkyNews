package com.example.skynews.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skynews.data.api.dto.RssFeedResponse
import com.example.skynews.domain.GetSkyNewsFeedUseCase
import com.example.skynews.util.ApiResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class SkyNewsViewModel @Inject constructor(private val getSkyNewsFeedUseCase: GetSkyNewsFeedUseCase): ViewModel() {

    private val _skyFeeds = MutableStateFlow<RssFeedResponse?>(null)
    val skyFeeds = _skyFeeds.asStateFlow()

    private val _loading = MutableStateFlow<Boolean>(false)
    val loading = _loading.asStateFlow()


    init{
        getSkyNewsFeed()
    }

    fun getSkyNewsFeed(){
        viewModelScope.launch(Dispatchers.IO) {
            _loading.value = true
            when(val res= getSkyNewsFeedUseCase.invoke()) {
                is ApiResult.Failure -> {
                    _skyFeeds.emit(null)
                    _loading.value = false
                }
                is ApiResult.Success -> {
                    _skyFeeds.value = res.data
                    _loading.value = false
                }

            }

        }
    }


}
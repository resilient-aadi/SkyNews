package com.example.skynews.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.skynews.MyApplication
import com.example.skynews.data.api.dto.RssFeedResponse
import com.example.skynews.data.api.dto.RssItem
import com.example.skynews.di.components.ActivityComponent
import com.example.skynews.di.components.ApplicationComponent
import com.example.skynews.di.components.DaggerActivityComponent
import com.example.skynews.di.modules.ActivityModule
import javax.inject.Inject

class MainActivity: AppCompatActivity() {

    @Inject
    lateinit var activityComponent: ActivityComponent

    @Inject
    lateinit var viewModel: SkyNewsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        injectDependencies()
        setContent {
            val news = viewModel.skyFeeds.collectAsStateWithLifecycle().value
            val loading = viewModel.loading.collectAsStateWithLifecycle().value

            if(loading)
            {
                CircularWavyProgressIndicator()
            }
            else{
                news?.channel?.items?.let{
                    SkyNewsFeedScreen(it)
                }
            }





        }

    }

    @Composable
    fun SkyNewsFeedScreen(news:List<RssItem> ){

        Box(){
            LazyColumn() {
                items(news){
                    NewsCard(it)

                }
            }
        }
    }

    @Composable
    fun NewsCard(item: RssItem){

        Column(modifier = Modifier.clickable{
            openUrl(item.link.orEmpty())
        }) {
            Text(item.title.orEmpty())
            Spacer(Modifier.height(2.dp))
            AsyncImage(item.mediaThumbnail?.url,null, modifier = Modifier.size(50.dp))
            Spacer(Modifier.height(2.dp))
            Text(item.description.orEmpty())
        }

    }
    private fun injectDependencies()
    {
        activityComponent = DaggerActivityComponent.builder().applicationComponent((application as? MyApplication)?.applicationComponent).activityModule(ActivityModule(this)).build()
        activityComponent.inject(this)
    }
    fun Context.openUrl(url: String) {
        val formattedUrl = if (!url.startsWith("http://") && !url.startsWith("https://")) {
            "https://$url"
        } else {
            url
        }

        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(formattedUrl))
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No browser found to open link", Toast.LENGTH_SHORT).show()
        }
    }

}
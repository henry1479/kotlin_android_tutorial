package com.henry1479.learninigproject

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.henry1479.learninigproject.components.InstagramProfileCard
import com.henry1479.learninigproject.components.MainScreen
import com.henry1479.learninigproject.domain.InstagramModel
import com.henry1479.learninigproject.ui.theme.LearningProjectTheme
import com.henry1479.learninigproject.viewmodels.FeedPostViewModel
import com.henry1479.learninigproject.viewmodels.MainViewModel

class MainActivity : ComponentActivity() {


    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        val feedPostViewModel = ViewModelProvider(this)[FeedPostViewModel::class.java]
        setContent {
            LearningProjectTheme {
                Box(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.background)
                        .padding(8.dp)
                        .fillMaxSize()
                ) {
                    MainScreen(feedPostViewModel)
                }
            }
        }
    }


    @Composable
    fun InstagramTest(
        viewModel: MainViewModel
    ) {
        val models = viewModel.models.observeAsState()
        LazyColumn() {
            val indexes = (0..500).toMutableList()
            items(indexes.count(), key = { it }) {
                val model = models.value?.get(it) as InstagramModel
                // состяние для свайпа
                val dismissState = rememberSwipeToDismissBoxState { 0.5f }
                // если напраления совпадают, то элемент удаляется из списка
                if(dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                    indexes.remove(it)
                    viewModel.deleteCard(model)
                }
                // компонент свайпа
                SwipeToDismissBox(
                    state = dismissState,
                    enableDismissFromStartToEnd = false,
                    backgroundContent = {
                        Box(
                            modifier = Modifier
                                .background(Color.Red)
                                .fillMaxSize()
                                .padding(16.dp),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            Text(
                                modifier = Modifier.padding(16.dp),
                                text = "Delete card",
                                color = Color.White,
                                fontSize = 24.sp
                            )

                        }
                    }
                ) {

                    InstagramProfileCard(model) { viewModel.changeFollowingStatus(model) }
                }
            }
        }
    }
}







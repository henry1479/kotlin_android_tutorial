package com.henry1479.learninigproject.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.henry1479.learninigproject.domain.FeedPost
import com.henry1479.learninigproject.domain.PostComment
import com.henry1479.learninigproject.states.HomeScreenState
import com.henry1479.learninigproject.viewmodels.FeedPostViewModel
import kotlin.collections.listOf

@Composable
fun VKHomeScreen(
    feedPostModel: FeedPostViewModel
) {
    // состояние экрана
    // может быть как посты, так и комментарии
    val screenState = feedPostModel.screenState.observeAsState(HomeScreenState.Initial)

    // В зависисмости от содержания
    // отображаются разные экраны
    when (val currentState = screenState.value) {
        is HomeScreenState.Posts -> {
            FeedPosts(currentState.posts, feedPostModel)
        }

        is HomeScreenState.Comments -> {
            CommentScreen(
                currentState.feedPost,
                currentState.comments,
                feedPostModel::comebackToFeedPosts
            )
        }

        is HomeScreenState.Initial -> Unit
    }


}


// отображение постов
@Composable
fun FeedPosts(
    posts: List<FeedPost>,
    feedPostModel: FeedPostViewModel
) {
    LazyColumn(
        contentPadding = PaddingValues(
            top = 16.dp,
            start = 8.dp,
            end = 8.dp,
            bottom = 72.dp,

            ),
        // вертикальное расстояние между карточками
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(posts, key = { it.id }) {

            val dismissState = rememberSwipeToDismissBoxState { 0.5f }
            if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                feedPostModel.deleteCard(it)
            }

            SwipeToDismissBox(
                // анимация при свайпе
                modifier = Modifier.animateItem(),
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

                PostCard(
                    feedPost = it,
                    // ссылка на метод модели вместо лямбды
                    onStatisticViewsListener = feedPostModel::updateCount,
                    onStatisticLikesListener = feedPostModel::updateCount,
                    onStatisticSharesListener = feedPostModel::updateCount,
                    onStatisticCommentsListener = feedPostModel::showComments
                )

            }
        }
    }
}


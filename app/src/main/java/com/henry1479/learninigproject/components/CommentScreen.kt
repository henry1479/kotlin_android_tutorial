package com.henry1479.learninigproject.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.henry1479.learninigproject.domain.FeedPost
import com.henry1479.learninigproject.domain.PostComment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentScreen(
    feedPost: FeedPost,
    postComments: List<PostComment> = emptyList(),
    onBackHandler: () -> Unit

) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Comment for  ${feedPost.id}")
                },
                navigationIcon = {
                    IconButton(onBackHandler ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                        // возвращение при нажатии кнопки назад
                        // панели управления
                        BackHandler() {
                            onBackHandler()
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            contentPadding = paddingValues
        ) {
            items(postComments, key = { it.id }) {
                PostCommentCard(it)
            }
        }
    }
}


@Composable
fun PostCommentCard(
    postComment: PostComment
) {
    Row {
        Image(
            painter = painterResource(postComment.avatar),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(
            modifier = Modifier.width(10.dp),
        )
        Column {
            Text(
                text = "creator: ${postComment.authorName}",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "content: ${postComment.content}",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "published: ${postComment.date}",
                color = MaterialTheme.colorScheme.onSecondary,
                fontSize = 12.sp
            )
        }
    }
}
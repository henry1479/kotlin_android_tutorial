package com.henry1479.learninigproject.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.henry1479.learninigproject.domain.FeedPost
import com.henry1479.learninigproject.domain.StatisticItem
import com.henry1479.learninigproject.domain.StatisticType


@Composable
fun PostCard(
    modifier: Modifier = Modifier,
    feedPost: FeedPost,
    // лямбды для отработки события клика по иконкам статистики
    onStatisticViewsListener: (StatisticItem, FeedPost) -> Unit,
    onStatisticCommentsListener: (FeedPost) -> Unit,
    onStatisticSharesListener: (StatisticItem, FeedPost) -> Unit,
    onStatisticLikesListener: (StatisticItem, FeedPost) -> Unit
) {
    Card(
        modifier = Modifier.padding(8.dp)
    ) {
        PostHeader(feedPost)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = feedPost.postContent)
        Spacer(modifier = Modifier.height(8.dp))
        Image(
            painter = painterResource(feedPost.postImageResId),
            contentDescription = null
        )

        Statistics(
            feedPost.statistics,
            feedPost,
            onViewsClickListener = onStatisticViewsListener,
            onCommentsClickListener = onStatisticCommentsListener,
            onSharesClickListener = onStatisticSharesListener,
            onLikesClickListener = onStatisticLikesListener,
        )
    }
}


@Composable
fun PostHeader(
    feedPost: FeedPost
) {
    Row(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth(),

        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(feedPost.avatarResId),
            contentDescription = null,
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column(
            Modifier.weight(1f)
        ) {
            Text(
                color = MaterialTheme.colorScheme.onPrimary,
                text = feedPost.communityName
            )
            Text(
                color = MaterialTheme.colorScheme.onSecondary,
                text = feedPost.datePublication
            )
        }
        // позволяет установить цвет иконки
        Icon(
            imageVector = Icons.Rounded.MoreVert,
            contentDescription = "menu bar",
            tint = MaterialTheme.colorScheme.onSecondary
        )
    }
}


@Composable
fun Statistics(
    statistics: List<StatisticItem>,
    model: FeedPost,
    onViewsClickListener: (StatisticItem, FeedPost) -> Unit,
    onCommentsClickListener: (FeedPost) -> Unit,
    onSharesClickListener: (StatisticItem, FeedPost) -> Unit,
    onLikesClickListener: (StatisticItem, FeedPost) -> Unit
) {
    Row {
        Row(
            modifier = Modifier.weight(1f)
        ) {
            val viewsItem = statistics.getItemByType(StatisticType.VIEWS)
            IconWithText(
                icon = Icons.Default.Face,
                text = viewsItem.count.toString(),
                onClickListener = { onViewsClickListener(viewsItem, model) }

            )
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val commentItem = statistics.getItemByType(StatisticType.COMMENTS)

            IconWithText(
                icon = Icons.Default.MailOutline,
                text = commentItem.count.toString(),
                onClickListener = { onCommentsClickListener(model) }

            )
            val sharesItem = statistics.getItemByType(StatisticType.SHARES)

            IconWithText(
                icon = Icons.Default.ArrowDropDown,
                text = sharesItem.count.toString(),
                onClickListener = { onSharesClickListener(sharesItem, model) }

            )
            val likesItem = statistics.getItemByType(StatisticType.LIKES)
            IconWithText(
                icon = Icons.Default.ThumbUp,
                text = likesItem.count.toString(),
                onClickListener = { onLikesClickListener(likesItem, model) }
            )

        }


    }

}

private fun List<StatisticItem>.getItemByType(type: StatisticType): StatisticItem {
    return this.find { it.type == type }
        ?: throw IllegalStateException("There are no statistics item in the statistics")
}

@Composable
fun IconWithText(
    icon: ImageVector,
    text: String,
    onClickListener: () -> Unit
) {
    Row(
        modifier = Modifier.clickable {
          onClickListener()
        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon, contentDescription = null,
            tint = MaterialTheme.colorScheme.onSecondary
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSecondary
        )
    }
}





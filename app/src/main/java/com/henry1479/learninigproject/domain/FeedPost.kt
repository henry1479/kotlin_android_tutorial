package com.henry1479.learninigproject.domain

import com.henry1479.learninigproject.R

data class FeedPost(
    val id: Int,
    val communityName: String = "/dev/null",
    val datePublication: String = "14:00",
    val avatarResId: Int = R.drawable.laptop,
    val postContent: String = "Lorem ipsum dolor sit avet, consecutar $id",
    val postImageResId: Int = R.drawable.questionary,
    val statistics: List<StatisticItem> = listOf<StatisticItem>(
        StatisticItem(StatisticType.VIEWS, 969),
        StatisticItem(StatisticType.COMMENTS, 146),
        StatisticItem(StatisticType.SHARES, 362),
        StatisticItem(StatisticType.LIKES, 57)
    )
)
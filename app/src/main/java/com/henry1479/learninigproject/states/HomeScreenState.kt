package com.henry1479.learninigproject.states

import com.henry1479.learninigproject.domain.FeedPost
import com.henry1479.learninigproject.domain.PostComment


sealed class HomeScreenState {
    object Initial: HomeScreenState()
    data class Posts(val posts: List<FeedPost>): HomeScreenState()
    data class Comments(val feedPost: FeedPost, val comments:  List<PostComment>): HomeScreenState()
}
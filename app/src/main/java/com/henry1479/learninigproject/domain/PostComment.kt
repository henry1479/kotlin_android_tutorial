package com.henry1479.learninigproject.domain

import com.henry1479.learninigproject.R

data class PostComment(
    val id: Int = 0,
    val authorName: String = "Henry 1479",
    val avatar: Int = R.drawable.instagram,
    val content: String = "Long comment text",
    val date: String = "23:00"
)
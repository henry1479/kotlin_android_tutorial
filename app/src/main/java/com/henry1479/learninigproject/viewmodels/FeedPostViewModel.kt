package com.henry1479.learninigproject.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.henry1479.learninigproject.domain.FeedPost
import com.henry1479.learninigproject.domain.PostComment
import com.henry1479.learninigproject.domain.StatisticItem
import com.henry1479.learninigproject.states.HomeScreenState

class FeedPostViewModel : ViewModel() {


    private val initialList = mutableListOf<FeedPost>().apply {
        repeat(10) {
            add(
                FeedPost(
                    id = it
                )
            )
        }
    }

    private val comments = listOf<PostComment>().toMutableList().apply {
        repeat(10) {
            add(PostComment(it))
        }
    }

    val initialState = HomeScreenState.Posts(initialList)

    // это состояние для экранов постов и комментарииев
    private val _screenState = MutableLiveData<HomeScreenState>(initialState)
    val screenState: LiveData<HomeScreenState> = _screenState


    // сохраненное состояние для возвращения обратно к постам
    var savedState: HomeScreenState? = initialState

    // эта логика работает только с постами
    fun updateCount(item: StatisticItem, model: FeedPost) {
        val currentState =  screenState.value
        if(currentState !is HomeScreenState.Posts) return
        val modifiedList = currentState.posts.toMutableList()
        val oldStatistics = model.statistics
        val newStatistics = oldStatistics.toMutableList().apply {
            replaceAll { oldItem ->
                if (oldItem.type == item.type) {
                    oldItem.copy(count = oldItem.count + 1)
                } else {
                    oldItem
                }
            }
        }

        val newModel = model.copy(statistics = newStatistics)
        val newPosts = modifiedList.apply {
            replaceAll {
                if (it.id == newModel.id) {
                    newModel
                } else {
                    it
                }
            }
        }
        _screenState.value  = HomeScreenState.Posts(newPosts)

    }

    // эта логика работает только с постами
    fun deleteCard(model: FeedPost) {
        val currentState =  screenState.value
        if(currentState !is HomeScreenState.Posts) return
        val modifiedList = currentState.posts.toMutableList()
        modifiedList.remove(model)
        _screenState.value = HomeScreenState.Posts(modifiedList)
    }


    fun showComments(feedPost: FeedPost) {
        savedState = screenState.value
        _screenState.value = HomeScreenState.Comments(feedPost, comments)
    }

    fun comebackToFeedPosts () {
        _screenState.value = savedState
    }
}
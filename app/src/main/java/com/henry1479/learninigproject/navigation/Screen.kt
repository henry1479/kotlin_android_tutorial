package com.henry1479.learninigproject.navigation


// экраны приложения
sealed class Screen (
    val route: String
) {
    companion object {
        const val ROUTE_NEWS_FEED = "news_feed"
        const val ROUTE_FAVORITE = "favorite"
        const val ROUTE_PROFILE = "profile"
    }

    object HomeScreen: Screen(ROUTE_NEWS_FEED)
    object FavoriteScreen: Screen(ROUTE_FAVORITE)
    object ProfileScreen: Screen(ROUTE_PROFILE)
}
package com.henry1479.learninigproject.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.henry1479.learninigproject.R
import com.henry1479.learninigproject.navigation.Screen

sealed class NavigationItem (
    val screen: Screen,
    val titleResId: Int,
    val icon: ImageVector
) {
    object Home: NavigationItem (
        screen = Screen.HomeScreen,
        titleResId = R.string.navigation_option_main,
        icon = Icons.Default.Home
    )

    object Favorite: NavigationItem (
        screen = Screen.FavoriteScreen,
        titleResId = R.string.navigation_option_favourite,
        icon = Icons.Default.Favorite
    )
    object Profile: NavigationItem (
        screen = Screen.ProfileScreen,
        titleResId = R.string.navigation_option_profile,
        icon = Icons.Default.Person
    )
}
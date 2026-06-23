package com.henry1479.learninigproject.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.henry1479.learninigproject.domain.FeedPost
import com.henry1479.learninigproject.navigation.AppNavGraph
import com.henry1479.learninigproject.navigation.rememberNavigationState
import com.henry1479.learninigproject.viewmodels.FeedPostViewModel
import kotlinx.coroutines.launch


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")

@Composable
fun MainScreen(
    feedPostModel: FeedPostViewModel
) {
    // состояние для снека
    val snackbarHostState = remember { SnackbarHostState() }
    // корутина для показа снека
    val scope = rememberCoroutineScope()
    // состояние для отображения кнопки
    val fabIsVisible = remember {
        mutableStateOf(true)
    }

    // состоние для навигации
    val navState = rememberNavigationState()



    Scaffold(
        // снек со своим состоянием
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },

        floatingActionButton = {
            // отображение кнопки в зависимости от состояния
            if (fabIsVisible.value) {
                FloatingActionButton({
                    scope.launch {
                        // показываем снек
                        val action = snackbarHostState.showSnackbar(
                            message = "This is snack-bar",
                            actionLabel = "Hide FAB",
                            duration = SnackbarDuration.Long
                        )
                        // при нажатии на hide FAB, скрывается снек и кнопка
                        if (action == SnackbarResult.ActionPerformed) {
                            fabIsVisible.value = false
                        }

                    }
                }) {
                    Icon(Icons.Filled.Favorite, contentDescription = null)
                }
            }
        },
        bottomBar = {
            BottomAppBar {
                val backStackEntry by navState.navController.currentBackStackEntryAsState()
                val currentScreen = backStackEntry?.destination?.route

                val items = listOf(
                    NavigationItem.Home,
                    NavigationItem.Favorite,
                    NavigationItem.Profile
                )

                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = currentScreen == item.screen.route,
                        onClick = {
                                    navState.navigateTo(item.screen.route)
                                  },
                        icon = {
                            Icon(imageVector = item.icon, contentDescription = null)
                        },
                        label = {
                            Text(text = stringResource(item.titleResId))
                        },

                        )
                }
            }
        }
    ) {
        AppNavGraph(
            navHostController = navState.navController,
            homeScreenContent = {
                VKHomeScreen(feedPostModel)
            },
            favouriteScreenContent = {
                Text("favourite screen")
            },
            profileScreenContent = {
                Text("profile screen")
            }
        )
    }
}

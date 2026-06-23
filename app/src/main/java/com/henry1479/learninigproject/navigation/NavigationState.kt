package com.henry1479.learninigproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController


// класс для рефакторинга навигации
class NavigationState(
    val navController: NavHostController
) {
    fun navigateTo(route: String) {
        navController.navigate(route) {
            // возвращаемся без лишних экранов
            popUpTo(navController.graph.startDestinationId) {
                // сохраняем при этом состояние
                saveState = true
            }
            // рекомпозируем при переходе каждый экран
            launchSingleTop = true
            // воссоздаем состояние
            restoreState = true
        }
    }
}


// фабричная функция для состояния навига
// создать хост контроллер можно только в компануемой функции
@Composable
fun rememberNavigationState(
    navController: NavHostController = rememberNavController()
): NavigationState {
    return NavigationState(navController)
}
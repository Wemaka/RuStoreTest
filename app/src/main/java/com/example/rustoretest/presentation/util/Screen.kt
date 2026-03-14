package com.example.rustoretest.presentation.util

sealed class Screen(val route: String) {
    object AppDetail : Screen("app_detail")
    object AppList : Screen("app_list")
}
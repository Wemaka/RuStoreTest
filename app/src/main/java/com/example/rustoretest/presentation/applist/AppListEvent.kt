package com.example.rustoretest.presentation.applist

sealed interface AppListEvent {
    data object UnderDevelopment : AppListEvent
}
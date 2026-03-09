package com.example.rustoretest.domain.applist

import com.example.rustoretest.domain.appdetails.Category

data class AppListItem(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val iconUrl: String,
)

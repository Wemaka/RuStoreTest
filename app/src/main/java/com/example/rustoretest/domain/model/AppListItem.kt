package com.example.rustoretest.domain.model

import com.example.rustoretest.domain.utils.Category

data class AppListItem(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val iconUrl: String,
)

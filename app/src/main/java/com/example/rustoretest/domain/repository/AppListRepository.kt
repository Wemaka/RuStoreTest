package com.example.rustoretest.domain.repository

import com.example.rustoretest.domain.model.AppListItem

interface AppListRepository {
    suspend fun getAllApp(): List<AppListItem>
}
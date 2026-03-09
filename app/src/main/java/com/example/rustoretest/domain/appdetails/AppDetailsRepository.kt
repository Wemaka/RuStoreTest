package com.example.rustoretest.domain.appdetails

import com.example.rustoretest.domain.applist.AppListItem
import kotlinx.coroutines.flow.Flow

interface AppDetailsRepository {
    suspend fun getAppDetails(id: String): Flow<AppDetails>

    suspend fun getAllApp(): List<AppListItem>
}
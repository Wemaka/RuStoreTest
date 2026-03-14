package com.example.rustoretest.domain.repository

import com.example.rustoretest.domain.model.AppDetails
import com.example.rustoretest.domain.model.AppListItem
import kotlinx.coroutines.flow.Flow

interface AppDetailsRepository {
    suspend fun getAppDetails(id: String): Flow<AppDetails>
}
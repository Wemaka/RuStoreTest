package com.example.rustoretest.data.remote.repository

import com.example.rustoretest.data.remote.AppApi
import com.example.rustoretest.data.remote.AppRemoteMapper
import com.example.rustoretest.domain.model.AppListItem
import com.example.rustoretest.domain.repository.AppListRepository
import okio.IOException
import javax.inject.Inject

class AppListRepositoryImpl @Inject constructor(
    private val appApi: AppApi,
    private val mapper: AppRemoteMapper,
) : AppListRepository {

    override suspend fun getAllApp(): List<AppListItem> {
        return try {
            appApi.getAllApp().map { app ->
                mapper.toDomain(app)
            }
        } catch (e: IOException) {
            emptyList()
        }
    }
}
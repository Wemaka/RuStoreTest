package com.example.rustoretest.data.appdetails

import com.example.rustoretest.data.appdetails.local.AppDetailsDao
import com.example.rustoretest.data.appdetails.local.AppDetailsEntityMapper
import com.example.rustoretest.domain.appdetails.AppDetails
import com.example.rustoretest.domain.appdetails.AppDetailsRepository
import com.example.rustoretest.domain.applist.AppListItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import okio.IOException
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    private val appApi: AppApi,
    private val dao: AppDetailsDao,
    private val mapper: AppDetailsMapper,
    private val entityMapper: AppDetailsEntityMapper,
) : AppDetailsRepository {

    override suspend fun getAppDetails(id: String): Flow<AppDetails> {
        return dao.getAppDetails(id).map { entity ->
            if (entity != null) {
                entityMapper.toDomain(entity)
            } else {
                val dto = appApi.getAppDetails(id)
                val domain = mapper.toDomain(dto)
                val entity = entityMapper.toEntity(domain)
                withContext(Dispatchers.IO) {
                    dao.insertAppDetails(entity)
                }
                domain
            }
        }
    }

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
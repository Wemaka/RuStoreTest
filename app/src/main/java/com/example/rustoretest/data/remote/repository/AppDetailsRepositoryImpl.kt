package com.example.rustoretest.data.remote.repository

import com.example.rustoretest.data.local.AppDetailsDao
import com.example.rustoretest.data.local.AppEntityMapper
import com.example.rustoretest.data.remote.AppApi
import com.example.rustoretest.data.remote.AppRemoteMapper
import com.example.rustoretest.domain.model.AppDetails
import com.example.rustoretest.domain.repository.AppDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    private val appApi: AppApi,
    private val dao: AppDetailsDao,
    private val mapper: AppRemoteMapper,
    private val entityMapper: AppEntityMapper,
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
}
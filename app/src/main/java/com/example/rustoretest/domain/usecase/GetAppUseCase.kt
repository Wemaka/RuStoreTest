package com.example.rustoretest.domain.usecase

import com.example.rustoretest.domain.model.AppDetails
import com.example.rustoretest.domain.repository.AppDetailsRepository
import kotlinx.coroutines.flow.Flow

class GetAppDetailsUseCase(
    private val appDetailsRepository: AppDetailsRepository,
) {
    suspend operator fun invoke(id: String): Flow<AppDetails> =
        appDetailsRepository.observeAppDetails(id)
}
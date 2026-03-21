package com.example.rustoretest.domain.usecase

import com.example.rustoretest.domain.model.AppListItem
import com.example.rustoretest.domain.repository.AppListRepository

class GetAllAppUseCase(
    private val appRepository: AppListRepository,
) {
    suspend operator fun invoke(): List<AppListItem> =
        appRepository.getAllApp()
}
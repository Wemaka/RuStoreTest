package com.example.rustoretest.domain.applist

import com.example.rustoretest.domain.appdetails.AppDetailsRepository

class GetAllAppUseCase(
    private val appRepository: AppDetailsRepository,
) {
    suspend operator fun invoke(): List<AppListItem> =
        appRepository.getAllApp()
}
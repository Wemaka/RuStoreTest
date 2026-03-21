package com.example.rustoretest.di

import android.app.Application
import androidx.room.Room
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.rustoretest.data.remote.AppApi
import com.example.rustoretest.data.remote.AppRemoteMapper
import com.example.rustoretest.data.remote.repository.AppDetailsRepositoryImpl
import com.example.rustoretest.data.local.AppDatabase
import com.example.rustoretest.data.local.AppDetailsDao
import com.example.rustoretest.data.local.AppEntityMapper
import com.example.rustoretest.data.remote.repository.AppListRepositoryImpl
import com.example.rustoretest.domain.repository.AppDetailsRepository
import com.example.rustoretest.domain.repository.AppListRepository
import com.example.rustoretest.domain.usecase.GetAppDetailsUseCase
import com.example.rustoretest.domain.usecase.GetAllAppUseCase
import dagger.Binds
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://185.103.109.134")
            .addConverterFactory(Json {
                ignoreUnknownKeys = true
            }.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideAppApi(retrofit: Retrofit): AppApi {
        return retrofit.create(AppApi::class.java)
    }

//    @Provides
//    @Singleton
//    fun provideAppDetailsRepository(appApi: AppApi): AppDetailsRepository {
//        return AppDetailsRepositoryImpl(appApi)
//    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetAllAppUseCase(repository: AppListRepository): GetAllAppUseCase {
        return GetAllAppUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideAppDetailsDao(database: AppDatabase): AppDetailsDao {
        return database.appDetailsDao()
    }

    @Provides
    @Singleton
    fun provideAppDetailsEntityMapper(): AppEntityMapper {
        return AppEntityMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppRemoteMapper {
        return AppRemoteMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(
        api: AppApi,
        dao: AppDetailsDao,
        mapper: AppRemoteMapper,
        entityMapper: AppEntityMapper
    ): AppDetailsRepository {
        return AppDetailsRepositoryImpl(api, dao, mapper, entityMapper)
    }

    @Provides
    @Singleton
    fun provideAppListRepository(
        api: AppApi,
        mapper: AppRemoteMapper
    ): AppListRepository {
        return AppListRepositoryImpl(api, mapper)
    }
}
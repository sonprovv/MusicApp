package com.client.learnjetpack.di

import com.client.learnjetpack.common.Constants
import com.client.learnjetpack.data.remote.ApiService
import com.client.learnjetpack.data.repository.MusicRepositoryImpl
import com.client.learnjetpack.domain.repository.MusicRepository
import com.client.learnjetpack.domain.usecase.GetCollectionListUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Accept-Language", "en")
                    .addHeader("userId", "e1a02de8f6580548")
                    .addHeader("token", "123")
                    .addHeader("Client-Type", "Android")
                    .addHeader("revision", "16")
                    .build()
                chain.proceed(request)
            }
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideMusicRepository(apiService: ApiService): MusicRepository {
        return MusicRepositoryImpl(apiService)
    }

    @Provides
    @Singleton
    fun provideGetCollectionListUseCase(
        repository: MusicRepository
    ): GetCollectionListUseCase {
        return GetCollectionListUseCase(repository)
    }
}

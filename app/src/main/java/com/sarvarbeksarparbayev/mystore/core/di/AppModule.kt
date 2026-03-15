package com.sarvarbeksarparbayev.mystore.core.di

import com.sarvarbeksarparbayev.mystore.data.local.CartDao
import com.sarvarbeksarparbayev.mystore.data.remote.FakeStoreApi
import com.sarvarbeksarparbayev.mystore.data.repository.CartRepositoryImpl
import com.sarvarbeksarparbayev.mystore.data.repository.ProductRepositoryImpl
import com.sarvarbeksarparbayev.mystore.domain.repository.CartRepository
import com.sarvarbeksarparbayev.mystore.domain.repository.ProductRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }
    @Provides
    @Singleton
    fun provideRetrofit(): FakeStoreApi = Retrofit.Builder()
        .baseUrl("https://fakestoreapi.com/")
        .client(provideOkHttpClient())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(FakeStoreApi::class.java)

    @Provides
    @Singleton
    fun provideRepository(api: FakeStoreApi): ProductRepository {
        return ProductRepositoryImpl(api)
    }
    @Provides
    @Singleton
    fun provideCartRepository(cartDao: CartDao): CartRepository {
        return CartRepositoryImpl(cartDao)
    }
}
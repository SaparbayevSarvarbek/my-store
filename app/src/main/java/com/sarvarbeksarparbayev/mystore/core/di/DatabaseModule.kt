package com.sarvarbeksarparbayev.mystore.core.di

import android.content.Context
import androidx.room.Room
import com.sarvarbeksarparbayev.mystore.data.local.CartDao
import com.sarvarbeksarparbayev.mystore.data.local.CartDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideCartDatabase(@ApplicationContext context: Context): CartDatabase {
        return Room.databaseBuilder(
            context,
            CartDatabase::class.java,
            "cart_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCartDao(db: CartDatabase): CartDao {
        return db.cartDao
    }
}
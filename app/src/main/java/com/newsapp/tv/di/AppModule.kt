package com.newsapp.tv.di

import android.content.Context
import androidx.room.Room
import com.newsapp.tv.data.db.NewsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideNewsDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
        context,
        NewsDatabase::class.java,
        "news_database"
    ).build()

    @Provides
    @Singleton
    fun provideRssFeedDao(db: NewsDatabase) = db.rssFeedDao()

    @Provides
    @Singleton
    fun provideNewsItemDao(db: NewsDatabase) = db.newsItemDao()

    @Provides
    @Singleton
    fun provideUserPreferencesDao(db: NewsDatabase) = db.userPreferencesDao()
} 
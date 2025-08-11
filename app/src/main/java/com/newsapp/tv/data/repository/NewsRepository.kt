package com.newsapp.tv.data.repository

import com.newsapp.tv.data.db.*
import com.newsapp.tv.data.model.*
import com.rometools.rome.io.SyndFeedInput
import com.rometools.rome.io.XmlReader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.withContext
import java.net.URL
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsRepository @Inject constructor(
    private val rssFeedDao: RssFeedDao,
    private val newsItemDao: NewsItemDao,
    private val userPreferencesDao: UserPreferencesDao
) {
    // RSS Feed operations
    fun getAllFeeds(): Flow<List<RssFeed>> = rssFeedDao.getAllFeeds()
    
    fun getFilteredFeeds(categories: Set<NewsCategory>, regions: Set<NewsRegion>): Flow<List<RssFeed>> = 
        rssFeedDao.getFilteredFeeds(categories, regions)

    suspend fun addFeed(feed: RssFeed) {
        rssFeedDao.insertFeed(feed)
    }

    suspend fun removeFeed(feed: RssFeed) {
        rssFeedDao.deleteFeed(feed)
    }
    
    suspend fun removeFeed(url: String) {
        rssFeedDao.deleteFeedByUrl(url)
    }

    suspend fun updateFeed(feed: RssFeed) {
        rssFeedDao.updateFeed(feed)
    }

    suspend fun clearAllFeeds() {
        rssFeedDao.clearAllFeeds()
    }

    // News operations
    fun getAllNews(): Flow<List<NewsItem>> = newsItemDao.getAllNews()
    
    fun getFilteredNews(categories: Set<NewsCategory>, regions: Set<NewsRegion>): Flow<List<NewsItem>> =
        newsItemDao.getFilteredNews(categories, regions)

    suspend fun fetchAndSaveNews(feed: RssFeed) {
        try {
            withContext(Dispatchers.IO) {
                val feedUrl = URL(feed.url)
                val input = SyndFeedInput()
                
                // Add connection timeout and user agent
                val connection = feedUrl.openConnection()
                connection.setRequestProperty("User-Agent", "NewsApp/1.0")
                connection.connectTimeout = 10000 // 10 seconds
                connection.readTimeout = 15000 // 15 seconds
                
                val xmlReader = XmlReader(connection.getInputStream())
                val syndFeed = input.build(xmlReader)
                
                val newsItems = syndFeed.entries.map { entry ->
                    NewsItem(
                        id = UUID.randomUUID().toString(),
                        title = entry.title ?: "",
                        description = entry.description?.value ?: entry.title ?: "",
                        link = entry.link ?: "",
                        category = feed.category,
                        region = feed.region,
                        publishDate = entry.publishedDate?.time ?: System.currentTimeMillis(),
                        isRead = false
                    )
                }
                newsItemDao.insertAllNews(newsItems)
                
                // Clean up old news (older than 7 days)
                val weekAgo = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000)
                newsItemDao.deleteOldNews(weekAgo)
            }
        } catch (e: Exception) {
            // Handle error (log or throw)
            e.printStackTrace()
            throw e // Re-throw to allow caller to handle
        }
    }

    suspend fun markNewsAsRead(newsId: String, isRead: Boolean) =
        newsItemDao.updateReadStatus(newsId, isRead)

    // User preferences operations
    fun getUserPreferences(): Flow<UserPreferences?> = userPreferencesDao.getUserPreferences()

    suspend fun updateUserPreferences(preferences: UserPreferences) =
        userPreferencesDao.insertUserPreferences(preferences)

    suspend fun updateDarkMode(isDarkMode: Boolean) =
        userPreferencesDao.updateDarkMode(isDarkMode)

    suspend fun updateAnimationPause(isPaused: Boolean) =
        userPreferencesDao.updateAnimationPause(isPaused)
}

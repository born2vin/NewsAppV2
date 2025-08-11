package com.newsapp.tv.data.db

import androidx.room.*
import com.newsapp.tv.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RssFeedDao {
    @Query("SELECT * FROM rss_feeds ORDER BY priorityRank DESC")
    fun getAllFeeds(): Flow<List<RssFeed>>

    @Query("SELECT * FROM rss_feeds WHERE category IN (:categories) AND region IN (:regions) ORDER BY priorityRank DESC")
    fun getFilteredFeeds(categories: Set<NewsCategory>, regions: Set<NewsRegion>): Flow<List<RssFeed>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeed(feed: RssFeed)

    @Delete
    suspend fun deleteFeed(feed: RssFeed)
    
    @Query("DELETE FROM rss_feeds WHERE url = :url")
    suspend fun deleteFeedByUrl(url: String)
    
    @Query("DELETE FROM rss_feeds")
    suspend fun clearAllFeeds()
    
    @Update
    suspend fun updateFeed(feed: RssFeed)
}

@Dao
interface NewsItemDao {
    @Query("SELECT * FROM news_items ORDER BY publishDate DESC")
    fun getAllNews(): Flow<List<NewsItem>>

    @Query("SELECT * FROM news_items WHERE category IN (:categories) AND region IN (:regions) ORDER BY publishDate DESC")
    fun getFilteredNews(categories: Set<NewsCategory>, regions: Set<NewsRegion>): Flow<List<NewsItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: NewsItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllNews(news: List<NewsItem>)

    @Query("DELETE FROM news_items WHERE publishDate < :timestamp")
    suspend fun deleteOldNews(timestamp: Long)

    @Query("UPDATE news_items SET isRead = :isRead WHERE id = :newsId")
    suspend fun updateReadStatus(newsId: String, isRead: Boolean)
}

@Dao
interface UserPreferencesDao {
    @Query("SELECT * FROM user_preferences WHERE id = 1")
    fun getUserPreferences(): Flow<UserPreferences?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserPreferences(preferences: UserPreferences)

    @Query("UPDATE user_preferences SET isDarkMode = :isDarkMode WHERE id = 1")
    suspend fun updateDarkMode(isDarkMode: Boolean)

    @Query("UPDATE user_preferences SET isAnimationPaused = :isPaused WHERE id = 1")
    suspend fun updateAnimationPause(isPaused: Boolean)
}

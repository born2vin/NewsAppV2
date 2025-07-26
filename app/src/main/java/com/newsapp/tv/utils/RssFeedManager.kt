package com.newsapp.tv.utils

import com.newsapp.tv.data.model.NewsCategory
import com.newsapp.tv.data.model.NewsRegion
import com.newsapp.tv.data.model.RssFeed
import com.newsapp.tv.data.repository.NewsRepository
import com.newsapp.tv.data.repository.RssFeedInitializer
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

/**
 * Utility class for managing RSS feeds
 */
object RssFeedManager {
    
    /**
     * Add a single RSS feed to the database
     */
    suspend fun addSingleFeed(
        repository: NewsRepository,
        url: String,
        category: NewsCategory,
        region: NewsRegion,
        priorityRank: Int = 5
    ): Boolean {
        return try {
            val rssFeed = RssFeed(
                url = url,
                category = category,
                region = region,
                priorityRank = priorityRank
            )
            repository.addFeed(rssFeed)
            true
        } catch (e: Exception) {
            println("Error adding RSS feed: ${e.message}")
            false
        }
    }
    
    /**
     * Add multiple RSS feeds at once
     */
    suspend fun addMultipleFeeds(
        repository: NewsRepository,
        feeds: List<RssFeed>
    ): Pair<Int, Int> {
        var successCount = 0
        var failureCount = 0
        
        feeds.forEach { feed ->
            if (addSingleFeed(repository, feed.url, feed.category, feed.region, feed.priorityRank)) {
                successCount++
            } else {
                failureCount++
            }
        }
        
        return Pair(successCount, failureCount)
    }
    
    /**
     * Add feeds from a list of URLs with specified category and region
     */
    suspend fun addFeedsFromUrls(
        repository: NewsRepository,
        urls: List<String>,
        category: NewsCategory,
        region: NewsRegion,
        priorityRank: Int = 5
    ): Pair<Int, Int> {
        val feeds = urls.map { url ->
            RssFeed(
                url = url,
                category = category,
                region = region,
                priorityRank = priorityRank
            )
        }
        return addMultipleFeeds(repository, feeds)
    }
    
    /**
     * Reset to default RSS feeds (clears existing and adds defaults)
     */
    suspend fun resetToDefaultFeeds(repository: NewsRepository): Pair<Int, Int> {
        return try {
            // Clear existing feeds
            repository.clearAllFeeds()
            
            // Add default feeds
            addMultipleFeeds(repository, RssFeedInitializer.defaultRssFeeds)
        } catch (e: Exception) {
            println("Error resetting feeds: ${e.message}")
            Pair(0, RssFeedInitializer.defaultRssFeeds.size)
        }
    }
    
    /**
     * Get current feed statistics
     */
    suspend fun getFeedStats(repository: NewsRepository): Map<String, Int> {
        val feeds = repository.getAllFeeds().first()
        return mapOf(
            "total" to feeds.size,
            "by_category" to feeds.groupBy { it.category }.size,
            "by_region" to feeds.groupBy { it.region }.size
        )
    }
    
    /**
     * Check if a feed URL already exists
     */
    suspend fun feedExists(repository: NewsRepository, url: String): Boolean {
        val feeds = repository.getAllFeeds().first()
        return feeds.any { it.url == url }
    }
    
    /**
     * Remove a feed by URL
     */
    suspend fun removeFeed(repository: NewsRepository, url: String): Boolean {
        return try {
            repository.removeFeed(url)
            true
        } catch (e: Exception) {
            println("Error removing RSS feed: ${e.message}")
            false
        }
    }
}

/**
 * Extension function for easy RSS feed addition
 */
suspend fun NewsRepository.addFeedsFromList(urls: List<String>, category: NewsCategory, region: NewsRegion) {
    RssFeedManager.addFeedsFromUrls(this, urls, category, region)
}

/**
 * Quick setup function for common RSS feeds
 */
suspend fun NewsRepository.setupCommonFeeds() {
    val commonFeeds = listOf(
        "https://timesofindia.indiatimes.com/rssfeedstopstories.cms" to Pair(NewsCategory.TOP_NEWS, NewsRegion.ASIA),
        "https://feeds.bbci.co.uk/news/rss.xml" to Pair(NewsCategory.TOP_NEWS, NewsRegion.GLOBAL),
        "https://techcrunch.com/feed/" to Pair(NewsCategory.TECH, NewsRegion.US),
        "https://www.espn.com/espn/rss/news" to Pair(NewsCategory.SPORTS, NewsRegion.US),
        "https://economictimes.indiatimes.com/rssfeedsdefault.cms" to Pair(NewsCategory.BUSINESS, NewsRegion.ASIA)
    )
    
    commonFeeds.forEach { (url, categoryRegion) ->
        val (category, region) = categoryRegion
        RssFeedManager.addSingleFeed(this, url, category, region, 10)
    }
}

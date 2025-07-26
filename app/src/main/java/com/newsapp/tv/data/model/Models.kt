package com.newsapp.tv.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class NewsCategory {
    TOP_NEWS, TECH, SPORTS, POLITICS, BUSINESS, ENTERTAINMENT
}

enum class NewsRegion {
    ASIA, EUROPE, US, GLOBAL
}

@Entity(tableName = "rss_feeds")
data class RssFeed(
    @PrimaryKey val url: String,
    val category: NewsCategory,
    val region: NewsRegion,
    val priorityRank: Int
)

@Entity(tableName = "news_items")
data class NewsItem(
    @PrimaryKey val id: String,
    val title: String,
    val description: String?,
    val link: String?,
    val category: NewsCategory,
    val region: NewsRegion,
    val publishDate: Long,
    val isRead: Boolean = false
)

@Entity(tableName = "user_preferences")
data class UserPreferences(
    @PrimaryKey val id: Int = 1, // Single instance
    val selectedCategories: Set<NewsCategory>,
    val selectedRegions: Set<NewsRegion>,
    val headlineDuration: Int, // in seconds
    val isDarkMode: Boolean = false,
    val isAnimationPaused: Boolean = false
) 
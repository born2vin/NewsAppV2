package com.newsapp.tv.data.repository

import com.newsapp.tv.data.model.NewsCategory
import com.newsapp.tv.data.model.NewsRegion
import com.newsapp.tv.data.model.RssFeed

object RssFeedInitializer {
    
    /**
     * Pre-configured RSS feeds organized by category and region
     */
    val defaultRssFeeds = listOf(
        // TOP NEWS - ASIA
        RssFeed(
            url = "https://timesofindia.indiatimes.com/rssfeedstopstories.cms",
            category = NewsCategory.TOP_NEWS,
            region = NewsRegion.ASIA,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://www.thehindu.com/news/national/feeder/default.rss",
            category = NewsCategory.TOP_NEWS,
            region = NewsRegion.ASIA,
            priorityRank = 9
        ),
        RssFeed(
            url = "https://indianexpress.com/feed/",
            category = NewsCategory.TOP_NEWS,
            region = NewsRegion.ASIA,
            priorityRank = 8
        ),
        
        // TOP NEWS - GLOBAL
        RssFeed(
            url = "https://feeds.bbci.co.uk/news/rss.xml",
            category = NewsCategory.TOP_NEWS,
            region = NewsRegion.GLOBAL,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://rss.cnn.com/rss/edition.rss",
            category = NewsCategory.TOP_NEWS,
            region = NewsRegion.GLOBAL,
            priorityRank = 9
        ),
        RssFeed(
            url = "https://feeds.reuters.com/reuters/topNews",
            category = NewsCategory.TOP_NEWS,
            region = NewsRegion.GLOBAL,
            priorityRank = 8
        ),
        
        // TECH NEWS
        RssFeed(
            url = "https://feeds.feedburner.com/ndtv/Tech",
            category = NewsCategory.TECH,
            region = NewsRegion.ASIA,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://techcrunch.com/feed/",
            category = NewsCategory.TECH,
            region = NewsRegion.US,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://www.wired.com/feed/rss",
            category = NewsCategory.TECH,
            region = NewsRegion.US,
            priorityRank = 9
        ),
        RssFeed(
            url = "https://feeds.arstechnica.com/arstechnica/index",
            category = NewsCategory.TECH,
            region = NewsRegion.US,
            priorityRank = 8
        ),
        
        // SPORTS NEWS
        RssFeed(
            url = "https://www.espncricinfo.com/rss/content/story/feeds/0.xml",
            category = NewsCategory.SPORTS,
            region = NewsRegion.ASIA,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://www.espn.com/espn/rss/news",
            category = NewsCategory.SPORTS,
            region = NewsRegion.US,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://www.skysports.com/rss/12040",
            category = NewsCategory.SPORTS,
            region = NewsRegion.EUROPE,
            priorityRank = 9
        ),
        
        // BUSINESS NEWS
        RssFeed(
            url = "https://economictimes.indiatimes.com/rssfeedsdefault.cms",
            category = NewsCategory.BUSINESS,
            region = NewsRegion.ASIA,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://feeds.bloomberg.com/markets/news.rss",
            category = NewsCategory.BUSINESS,
            region = NewsRegion.GLOBAL,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://feeds.fortune.com/fortune/headlines",
            category = NewsCategory.BUSINESS,
            region = NewsRegion.US,
            priorityRank = 9
        ),
        
        // POLITICS NEWS
        RssFeed(
            url = "https://feeds.bbci.co.uk/news/politics/rss.xml",
            category = NewsCategory.POLITICS,
            region = NewsRegion.EUROPE,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://rss.cnn.com/rss/edition.rss",
            category = NewsCategory.POLITICS,
            region = NewsRegion.US,
            priorityRank = 9
        ),
        
        // ENTERTAINMENT NEWS
        RssFeed(
            url = "https://www.bollywoodhungama.com/rss/news.xml",
            category = NewsCategory.ENTERTAINMENT,
            region = NewsRegion.ASIA,
            priorityRank = 10
        ),
        RssFeed(
            url = "https://feeds.bbci.co.uk/news/entertainment_and_arts/rss.xml",
            category = NewsCategory.ENTERTAINMENT,
            region = NewsRegion.EUROPE,
            priorityRank = 9
        ),
        RssFeed(
            url = "https://rss.cnn.com/rss/edition_entertainment.rss",
            category = NewsCategory.ENTERTAINMENT,
            region = NewsRegion.US,
            priorityRank = 8
        )
    )
    
    /**
     * Get feeds by category
     */
    fun getFeedsByCategory(category: NewsCategory): List<RssFeed> {
        return defaultRssFeeds.filter { it.category == category }
    }
    
    /**
     * Get feeds by region
     */
    fun getFeedsByRegion(region: NewsRegion): List<RssFeed> {
        return defaultRssFeeds.filter { it.region == region }
    }
    
    /**
     * Get feeds by category and region
     */
    fun getFeedsByCategoryAndRegion(category: NewsCategory, region: NewsRegion): List<RssFeed> {
        return defaultRssFeeds.filter { it.category == category && it.region == region }
    }
}

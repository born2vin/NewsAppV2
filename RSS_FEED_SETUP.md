# RSS Feed Setup Guide

This guide explains how to add RSS feeds to the NewsApp database.

## Quick Setup Methods

### 1. Automatic Setup (Recommended)
The app automatically adds 20+ pre-configured RSS feeds on first launch:
- **Times of India** (Top News - Asia)
- **BBC News** (Top News - Global)
- **TechCrunch** (Tech - US)
- **ESPN** (Sports - US)
- **Economic Times** (Business - Asia)
- And many more...

### 2. Manual Feed Addition

#### Add Single Feed
```kotlin
// In your ViewModel or Repository
viewModelScope.launch {
    val success = RssFeedManager.addSingleFeed(
        repository = newsRepository,
        url = "https://example.com/rss",
        category = NewsCategory.TECH,
        region = NewsRegion.US,
        priorityRank = 5
    )
}
```

#### Add Multiple Feeds
```kotlin
// Add multiple feeds at once
viewModelScope.launch {
    val urls = listOf(
        "https://techcrunch.com/feed/",
        "https://www.wired.com/feed/rss",
        "https://feeds.arstechnica.com/arstechnica/index"
    )
    
    val (successCount, failureCount) = RssFeedManager.addFeedsFromUrls(
        repository = newsRepository,
        urls = urls,
        category = NewsCategory.TECH,
        region = NewsRegion.US,
        priorityRank = 8
    )
    
    println("Added $successCount feeds, failed: $failureCount")
}
```

#### Using Extension Functions
```kotlin
// Quick setup with common feeds
viewModelScope.launch {
    newsRepository.setupCommonFeeds()
}

// Add from URL list
viewModelScope.launch {
    val urls = listOf(
        "https://timesofindia.indiatimes.com/rssfeedstopstories.cms",
        "https://feeds.bbci.co.uk/news/rss.xml"
    )
    newsRepository.addFeedsFromList(urls, NewsCategory.TOP_NEWS, NewsRegion.ASIA)
}
```

### 3. Reset to Defaults
```kotlin
viewModelScope.launch {
    val (success, failure) = RssFeedManager.resetToDefaultFeeds(newsRepository)
    println("Reset complete: $success added, $failure failed")
}
```

### 4. Check Feed Statistics
```kotlin
viewModelScope.launch {
    val stats = RssFeedManager.getFeedStats(newsRepository)
    println("Total feeds: ${stats["total"]}")
    println("Categories: ${stats["by_category"]}")
    println("Regions: ${stats["by_region"]}")
}
```

## Available Categories & Regions

### Categories
- `NewsCategory.TOP_NEWS`
- `NewsCategory.TECH`
- `NewsCategory.SPORTS`
- `NewsCategory.POLITICS`
- `NewsCategory.BUSINESS`
- `NewsCategory.ENTERTAINMENT`

### Regions
- `NewsRegion.ASIA`
- `NewsRegion.EUROPE`
- `NewsRegion.US`
- `NewsRegion.GLOBAL`

## Pre-configured Feeds

The app includes these RSS feeds by default:

### Top News (Asia)
- Times of India
- The Hindu
- Indian Express

### Top News (Global)
- BBC News
- CNN
- Reuters

### Tech News
- NDTV Tech (Asia)
- TechCrunch (US)
- Wired (US)
- Ars Technica (US)

### Sports News
- ESPN Cricinfo (Asia)
- ESPN (US)
- Sky Sports (Europe)

### Business News
- Economic Times (Asia)
- Bloomberg Markets (Global)
- Fortune (US)

### Politics News
- BBC Politics (Europe)
- CNN Politics (US)

### Entertainment News
- Bollywood Hungama (Asia)
- BBC Entertainment (Europe)
- CNN Entertainment (US)

## Priority System
- **Priority 10**: Highest priority (main sources)
- **Priority 9-8**: Secondary sources
- **Priority 5**: Default for custom feeds
- **Priority 1**: Lowest priority

## Database Schema
```sql
CREATE TABLE rss_feeds (
    url TEXT PRIMARY KEY,
    category TEXT NOT NULL,
    region TEXT NOT NULL,
    priority_rank INTEGER DEFAULT 5
);
```

## Usage in Settings Screen
The Settings screen already includes functionality to:
- Add custom RSS feeds via URL
- Select category and region for each feed
- View current feeds (implicitly through news content)
- Remove feeds (via database operations)

## Troubleshooting
- **Feed not loading**: Check if URL is valid RSS format
- **Duplicate feeds**: The system automatically prevents duplicates
- **No news appearing**: Ensure feeds are selected in categories/regions
- **Slow loading**: Reduce priority rank for less important feeds

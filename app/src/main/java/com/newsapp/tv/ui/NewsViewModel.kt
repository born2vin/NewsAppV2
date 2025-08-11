package com.newsapp.tv.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.newsapp.tv.data.model.*
import com.newsapp.tv.data.repository.NewsRepository
import com.newsapp.tv.data.repository.RssFeedInitializer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

data class NewsUiState(
    val currentNews: NewsItem? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isDarkMode: Boolean = false,
    val isAnimationPaused: Boolean = false,
    val headlineDuration: Int = 10, // default 5 seconds
    val selectedCategories: Set<NewsCategory> = setOf(),
    val selectedRegions: Set<NewsRegion> = setOf(),
    val allNewsItems: List<NewsItem> = listOf(), // Added to track all loaded news
    val allRssFeeds: List<RssFeed> = listOf()
)

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    private var currentNewsIndex = 0
    private var newsItems = listOf<NewsItem>()
    private var randomIndices = mutableListOf<Int>()
    private var currentRandomIndex = 0

    init {
        loadUserPreferences()
        addDefaultFeeds()
        loadAllRssFeeds()
        // Delay refreshNews to ensure feeds are loaded first
        viewModelScope.launch {
            delay(10000) // Reduced delay since we're adding multiple feeds
            refreshNews()
        }
    }

    private fun addDefaultFeeds() {
        viewModelScope.launch {
            // Add all default RSS feeds from the initializer
            val existingFeeds = repository.getAllFeeds().first()
            val existingUrls = existingFeeds.map { it.url }.toSet()
            
            // Only add feeds that don't already exist
            val newFeeds = RssFeedInitializer.defaultRssFeeds.filter { 
                it.url !in existingUrls 
            }
            
            newFeeds.forEach { feed ->
                repository.addFeed(feed)
            }
            
            println("Added ${newFeeds.size} new RSS feeds")
        }
    }

    private fun loadAllRssFeeds() {
        viewModelScope.launch {
            repository.getAllFeeds().collect { feeds ->
                _uiState.update { it.copy(allRssFeeds = feeds) }
            }
        }
    }

    private fun loadUserPreferences() {
        viewModelScope.launch {
            repository.getUserPreferences().collect { prefs ->
                val defaultCategories = setOf(NewsCategory.TOP_NEWS)
                val defaultRegions = setOf(NewsRegion.ASIA)
                
                val preferences = prefs ?: UserPreferences(
                    selectedCategories = defaultCategories,
                    selectedRegions = defaultRegions,
                    headlineDuration = 10,
                    isDarkMode = false,
                    isAnimationPaused = false
                )
                
                _uiState.update { state ->
                    state.copy(
                        isDarkMode = preferences.isDarkMode,
                        isAnimationPaused = preferences.isAnimationPaused,
                        headlineDuration = preferences.headlineDuration,
                        selectedCategories = preferences.selectedCategories,
                        selectedRegions = preferences.selectedRegions
                    )
                }
                
                // Save default preferences if none exist
                if (prefs == null) {
                    repository.updateUserPreferences(preferences)
                }
            }
        }
    }

    private fun refreshNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            try {
                // First, fetch new news from RSS feeds
                repository.getFilteredFeeds(
                    _uiState.value.selectedCategories,
                    _uiState.value.selectedRegions
                ).collect { feeds ->
                    if (feeds.isEmpty()) {
                        // No feeds available, check all feeds
                        repository.getAllFeeds().collect { allFeeds ->
                            if (allFeeds.isEmpty()) {
                                _uiState.update { it.copy(
                                    currentNews = null,
                                    isLoading = false,
                                    error = "No RSS feeds configured"
                                )}
                            } else {
                                // Process all available feeds
                                processFeedsAndLoadNews(allFeeds)
                            }
                        }
                    } else {
                        // Process filtered feeds
                        processFeedsAndLoadNews(feeds)
                    }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(
                    isLoading = false,
                    error = "Failed to load news: ${e.message ?: "Unknown error occurred"}"
                )}
                e.printStackTrace()
            }
        }
    }

    private suspend fun processFeedsAndLoadNews(feeds: List<RssFeed>) {
        val successfulFeeds = mutableListOf<String>()
        val failedFeeds = mutableListOf<String>()
        
        feeds.forEach { feed ->
            try {
                repository.fetchAndSaveNews(feed)
                successfulFeeds.add(feed.url)
            } catch (e: Exception) {
                failedFeeds.add(feed.url)
                e.printStackTrace()
            }
        }
        
        // Log feed processing results
        println("Successfully processed ${successfulFeeds.size} feeds")
        if (failedFeeds.isNotEmpty()) {
            println("Failed to process ${failedFeeds.size} feeds: ${failedFeeds.joinToString()}")
        }
        
        // After processing all feeds, get news from database
        repository.getFilteredNews(
            _uiState.value.selectedCategories,
            _uiState.value.selectedRegions
        ).collect { news ->
            if (news.isNotEmpty()) {
                // Ensure we have at least 10 news items
                val sufficientNews = if (news.size < 10) {
                    // If less than 10, duplicate with slight variations
                    val baseNews = news.toMutableList()
                    while (baseNews.size < 10) {
                        baseNews.addAll(news)
                    }
                    baseNews.take(45) // Load 15 for buffer
                } else {
                    news.take(45) // Load 15 for buffer
                }
                
                newsItems = sufficientNews
                generateRandomIndices()
                
                currentNewsIndex = randomIndices.firstOrNull() ?: 0
                _uiState.update { it.copy(
                    currentNews = newsItems.getOrNull(currentNewsIndex),
                    allNewsItems = newsItems,
                    isLoading = false,
                    error = null
                )}
            } else {
                _uiState.update { it.copy(
                    currentNews = null,
                    isLoading = false,
                    error = if (successfulFeeds.isEmpty()) "No news found in feeds" else null
                )}
            }
        }
    }

    private fun generateRandomIndices() {
        randomIndices.clear()
        if (newsItems.isNotEmpty()) {
            // Create list of all indices except current
            val availableIndices = (0 until newsItems.size).toMutableList()
            availableIndices.remove(currentNewsIndex)
            
            // Shuffle and take up to available size
            randomIndices.addAll(availableIndices.shuffled())
        }
    }

    fun nextNews() {
        if (newsItems.isEmpty()) return
        
        // Use random indices for non-repeating random selection
        if (randomIndices.isEmpty() || currentRandomIndex >= randomIndices.size - 1) {
            generateRandomIndices()
            currentRandomIndex = 0
        } else {
            currentRandomIndex++
        }
        
        val nextIndex = randomIndices.getOrNull(currentRandomIndex) ?: 
                       ((currentNewsIndex + 1) % newsItems.size)
        
        currentNewsIndex = nextIndex
        _uiState.update { it.copy(currentNews = newsItems[currentNewsIndex]) }
        
        // Mark as read
        viewModelScope.launch {
            newsItems[currentNewsIndex].id.let { id ->
                repository.markNewsAsRead(id, true)
            }
        }
    }

    fun previousNews() {
        if (newsItems.isEmpty()) return
        
        // For previous, just go to last random index or wrap around
        if (currentRandomIndex > 0) {
            currentRandomIndex--
            currentNewsIndex = randomIndices[currentRandomIndex]
        } else {
            // Wrap to end
            currentRandomIndex = randomIndices.size - 1
            currentNewsIndex = randomIndices.getOrNull(currentRandomIndex) ?: 
                              (newsItems.size - 1)
        }
        
        _uiState.update { it.copy(currentNews = newsItems[currentNewsIndex]) }
    }

    fun updatePreferences(
        categories: Set<NewsCategory>? = null,
        regions: Set<NewsRegion>? = null,
        headlineDuration: Int? = null,
        isDarkMode: Boolean? = null
    ) {
        viewModelScope.launch {
            val currentPrefs = _uiState.value
            val newPrefs = UserPreferences(
                selectedCategories = categories ?: currentPrefs.selectedCategories,
                selectedRegions = regions ?: currentPrefs.selectedRegions,
                headlineDuration = headlineDuration ?: currentPrefs.headlineDuration,
                isDarkMode = isDarkMode ?: currentPrefs.isDarkMode,
                isAnimationPaused = currentPrefs.isAnimationPaused
            )
            repository.updateUserPreferences(newPrefs)
            
            // Update UI state before refreshing news
            _uiState.update { state ->
                state.copy(
                    selectedCategories = newPrefs.selectedCategories,
                    selectedRegions = newPrefs.selectedRegions,
                    headlineDuration = newPrefs.headlineDuration,
                    isDarkMode = newPrefs.isDarkMode
                )
            }
            
            // Refresh news if categories or regions changed
            if (categories != null || regions != null) {
                refreshNews()
            }
        }
    }

    fun toggleAnimationPause() {
        viewModelScope.launch {
            val newPauseState = !_uiState.value.isAnimationPaused
            repository.updateAnimationPause(newPauseState)
            _uiState.update { it.copy(isAnimationPaused = newPauseState) }
        }
    }

    fun toggleDarkMode() {
        viewModelScope.launch {
            val newDarkMode = !_uiState.value.isDarkMode
            repository.updateDarkMode(newDarkMode)
            _uiState.update { it.copy(isDarkMode = newDarkMode) }
        }
    }

    fun addRssFeed(url: String, category: NewsCategory, region: NewsRegion) {
        viewModelScope.launch {
            try {
                val rssFeed = RssFeed(
                    url = url,
                    category = category,
                    region = region,
                    priorityRank = 1 // Default priority for custom feeds
                )
                repository.addFeed(rssFeed)
                // Refresh news to include the new feed
                refreshNews() // <--- Call refreshNews()
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Failed to add feed: ${e.message}") }
                e.printStackTrace()
            }
        }
    }



    fun removeRssFeed(url: String) {
        viewModelScope.launch {
            try {
                repository.removeFeed(url)
                // Refresh news to exclude the removed feed
                refreshNews()
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Failed to remove RSS feed: ${e.message}") }
            }
        }
    }

    fun updateRssFeed(feed: RssFeed) {
        viewModelScope.launch {
            try {
                repository.updateFeed(feed)
                // Refresh news to reflect the updated feed
                refreshNews()
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Failed to update RSS feed: ${e.message}") }
            }
        }
    }

    // New function to force refresh news
    fun forceRefreshNews() {
        refreshNews()
    }
}

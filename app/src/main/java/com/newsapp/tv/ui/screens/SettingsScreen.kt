package com.newsapp.tv.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextField
import com.newsapp.tv.data.model.NewsCategory
import com.newsapp.tv.data.model.NewsRegion
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.newsapp.tv.data.model.RssFeed
import com.newsapp.tv.ui.NewsUiState

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: NewsUiState,
    onCategoriesSelected: (Set<NewsCategory>) -> Unit,
    onRegionsSelected: (Set<NewsRegion>) -> Unit,
    onDurationChanged: (Int) -> Unit,
    onDarkModeToggled: () -> Unit,
    onAnimationPauseToggled: () -> Unit,
    onAddRssFeed: (String, NewsCategory, NewsRegion) -> Unit,
    onRemoveRssFeed: (String) -> Unit,
    onUpdateRssFeed: (RssFeed) -> Unit,
    allFeeds: List<RssFeed>,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineLarge
        )
        
        // Tab navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { selectedTab = 0 },
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text("Preferences")
            }
            Button(
                onClick = { selectedTab = 1 },
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text("RSS Feeds")
            }
        }
        
        when (selectedTab) {
            0 -> PreferencesTab(
                uiState = uiState,
                onCategoriesSelected = onCategoriesSelected,
                onRegionsSelected = onRegionsSelected,
                onDurationChanged = onDurationChanged,
                onDarkModeToggled = onDarkModeToggled,
                onAnimationPauseToggled = onAnimationPauseToggled
            )
            1 -> RssFeedsTab(
                allFeeds = allFeeds,
                onAddRssFeed = onAddRssFeed,
                onRemoveRssFeed = onRemoveRssFeed,
                onUpdateRssFeed = onUpdateRssFeed
            )
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun PreferencesTab(
    uiState: NewsUiState,
    onCategoriesSelected: (Set<NewsCategory>) -> Unit,
    onRegionsSelected: (Set<NewsRegion>) -> Unit,
    onDurationChanged: (Int) -> Unit,
    onDarkModeToggled: () -> Unit,
    onAnimationPauseToggled: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            // Categories
            Column {
                Text(
                    text = "News Categories",
                    style = MaterialTheme.typography.titleLarge
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    NewsCategory.values().forEach { category ->
                        FilterChip(
                            selected = category in uiState.selectedCategories,
                            onClick = {
                                val newCategories = uiState.selectedCategories.toMutableSet()
                                if (category in newCategories) {
                                    newCategories.remove(category)
                                } else {
                                    newCategories.add(category)
                                }
                                onCategoriesSelected(newCategories)
                            },
                            content = { Text(category.name) }
                        )
                    }
                }
            }
        }
        
        item {
            // Regions
            Column {
                Text(
                    text = "News Regions",
                    style = MaterialTheme.typography.titleLarge
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    NewsRegion.values().forEach { region ->
                        FilterChip(
                            selected = region in uiState.selectedRegions,
                            onClick = {
                                val newRegions = uiState.selectedRegions.toMutableSet()
                                if (region in newRegions) {
                                    newRegions.remove(region)
                                } else {
                                    newRegions.add(region)
                                }
                                onRegionsSelected(newRegions)
                            },
                            content = { Text(region.name) }
                        )
                    }
                }
            }
        }
        
        item {
            // Headline Duration
            Column {
                Text(
                    text = "Headline Duration (seconds)",
                    style = MaterialTheme.typography.titleLarge
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    listOf(3, 5, 10, 15, 20).forEach { duration ->
                        FilterChip(
                            selected = duration == uiState.headlineDuration,
                            onClick = { onDurationChanged(duration) },
                            content = { Text("$duration s") }
                        )
                    }
                }
            }
        }
        
        item {
            // Dark Mode Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dark Mode",
                    style = MaterialTheme.typography.titleLarge
                )
                Switch(
                    checked = uiState.isDarkMode,
                    onCheckedChange = { onDarkModeToggled() }
                )
            }
        }
        
        item {
            // Animation Pause Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Pause Animation",
                    style = MaterialTheme.typography.titleLarge
                )
                Switch(
                    checked = uiState.isAnimationPaused,
                    onCheckedChange = { onAnimationPauseToggled() }
                )
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun RssFeedsTab(
    allFeeds: List<RssFeed>,
    onAddRssFeed: (String, NewsCategory, NewsRegion) -> Unit,
    onRemoveRssFeed: (String) -> Unit,
    onUpdateRssFeed: (RssFeed) -> Unit,
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var editingFeed by remember { mutableStateOf<RssFeed?>(null) }
    
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Manage RSS Feeds",
                style = MaterialTheme.typography.titleLarge
            )
            
            Button(
                onClick = { showAddDialog = true },
                content = { Text("Add New Feed") }
            )
        }
        
        if (allFeeds.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No RSS feeds configured. Add your first feed to get started!",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(allFeeds) { feed ->
                    RssFeedItem(
                        feed = feed,
                        onRemove = { onRemoveRssFeed(feed.url) },
                        onEdit = { editingFeed = feed }
                    )
                }
            }
        }
    }
    
    if (showAddDialog) {
        AddEditRssFeedDialog(
            onDismiss = { showAddDialog = false },
            onSave = { url, category, region ->
                onAddRssFeed(url, category, region)
                showAddDialog = false
            }
        )
    }
    
    editingFeed?.let { feed ->
        AddEditRssFeedDialog(
            feed = feed,
            onDismiss = { editingFeed = null },
            onSave = { url, category, region ->
                val updatedFeed = feed.copy(
                    url = url,
                    category = category,
                    region = region
                )
                onUpdateRssFeed(updatedFeed)
                editingFeed = null
            }
        )
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun RssFeedItem(
    feed: RssFeed,
    onRemove: () -> Unit,
    onEdit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        onClick = onEdit
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = feed.url,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AssistChip(
                        onClick = { },
                        content = { Text(feed.category.name) }
                    )
                    AssistChip(
                        onClick = { },
                        content = { Text(feed.region.name) }
                    )
                }
            }
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onEdit,
                    content = { Text("✏️") }
                )
                IconButton(
                    onClick = onRemove,
                    content = { Text("🗑️") }
                )
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun AddEditRssFeedDialog(
    feed: RssFeed? = null,
    onDismiss: () -> Unit,
    onSave: (String, NewsCategory, NewsRegion) -> Unit
) {
    var rssUrl by remember { mutableStateOf(feed?.url ?: "") }
    var selectedCategory by remember { mutableStateOf(feed?.category ?: NewsCategory.TOP_NEWS) }
    var selectedRegion by remember { mutableStateOf(feed?.region ?: NewsRegion.ASIA) }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (feed != null) "Edit RSS Feed" else "Add RSS Feed") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // URL Input
                TextField(
                    value = rssUrl,
                    onValueChange = { rssUrl = it },
                    label = { Text("RSS Feed URL") },
                    placeholder = { Text("https://example.com/rss") },
                )
                
                // Category Selection
                Column {
                    Text("Category", style = MaterialTheme.typography.bodyLarge)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        NewsCategory.values().forEach { category ->
                            FilterChip(
                                selected = category == selectedCategory,
                                onClick = { selectedCategory = category },
                                content = { Text(category.name) }
                            )
                        }
                    }
                }
                
                // Region Selection
                Column {
                    Text("Region", style = MaterialTheme.typography.bodyLarge)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        NewsRegion.values().forEach { region ->
                            FilterChip(
                                selected = region == selectedRegion,
                                onClick = { selectedRegion = region },
                                content = { Text(region.name) }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (rssUrl.isNotBlank()) {
                        onSave(rssUrl, selectedCategory, selectedRegion)
                    }
                },
                enabled = rssUrl.isNotBlank()
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            Button(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}

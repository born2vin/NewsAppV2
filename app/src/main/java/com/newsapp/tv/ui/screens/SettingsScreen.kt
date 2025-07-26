package com.newsapp.tv.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*
import com.newsapp.tv.data.model.NewsCategory
import com.newsapp.tv.data.model.NewsRegion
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
    modifier: Modifier = Modifier
) {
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

        // Add Custom RSS Feed
        Column {
            Text(
                text = "Add Custom RSS Feed",
                style = MaterialTheme.typography.titleLarge
            )
            
            var rssUrl by remember { mutableStateOf("") }
            var selectedCategory by remember { mutableStateOf(NewsCategory.TOP_NEWS) }
            var selectedRegion by remember { mutableStateOf(NewsRegion.ASIA) }
            
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // URL Input
                androidx.compose.material3.TextField(
                    value = rssUrl,
                    onValueChange = { rssUrl = it },
                    placeholder = { Text("Enter RSS feed URL") },
                    modifier = Modifier.fillMaxWidth()
                )
                
                // Category Selection
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Category:", style = MaterialTheme.typography.bodyLarge)
                    NewsCategory.values().forEach { category ->
                        FilterChip(
                            selected = category == selectedCategory,
                            onClick = { selectedCategory = category },
                            content = { Text(category.name) }
                        )
                    }
                }
                
                // Region Selection
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Region:", style = MaterialTheme.typography.bodyLarge)
                    NewsRegion.values().forEach { region ->
                        FilterChip(
                            selected = region == selectedRegion,
                            onClick = { selectedRegion = region },
                            content = { Text(region.name) }
                        )
                    }
                }
                
                // Add Button
                Button(
                    onClick = {
                        if (rssUrl.isNotBlank()) {
                            onAddRssFeed(rssUrl, selectedCategory, selectedRegion)
                            rssUrl = "" // Clear input after adding
                        }
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Add RSS Feed")
                }
            }
        }
    }
}

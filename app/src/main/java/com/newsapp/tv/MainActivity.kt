package com.newsapp.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.darkColorScheme
import androidx.tv.material3.lightColorScheme
import com.newsapp.tv.ui.NewsViewModel
import com.newsapp.tv.ui.screens.NewsScreen
import com.newsapp.tv.ui.screens.SettingsScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            val viewModel: NewsViewModel by viewModels()
            val uiState by viewModel.uiState.collectAsState()
            var showSettings by remember { mutableStateOf(false) }

            MaterialTheme(
                colorScheme = if (uiState.isDarkMode) {
                    darkColorScheme()
                } else {
                    lightColorScheme()
                }
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (showSettings) {
                        SettingsScreen(
                            uiState = uiState,
                            onCategoriesSelected = { categories ->
                                viewModel.updatePreferences(categories = categories)
                            },
                            onRegionsSelected = { regions ->
                                viewModel.updatePreferences(regions = regions)
                            },
                            onDurationChanged = { duration ->
                                viewModel.updatePreferences(headlineDuration = duration)
                            },
                            onDarkModeToggled = {
                                viewModel.toggleDarkMode()
                            },
                            onAnimationPauseToggled = {
                                viewModel.toggleAnimationPause()
                            },
                            onAddRssFeed = { url, category, region ->
                                viewModel.addRssFeed(url, category, region)
                            },
                            onRemoveRssFeed = { url ->
                                viewModel.removeRssFeed(url)
                            },
                            onUpdateRssFeed = { feed ->
                                viewModel.updateRssFeed(feed)
                            },
                            allFeeds = uiState.allRssFeeds
                        )
                    } else {
                        NewsScreen(
                            uiState = uiState,
                            onNextNews = { viewModel.nextNews() },
                            onPreviousNews = { viewModel.previousNews() },
                            onSettingsClick = { showSettings = true }
                        )
                    }
                }
            }

            // Handle key events for navigation
            LaunchedEffect(Unit) {
                // Handle key events to toggle settings with menu button
                window.decorView.setOnKeyListener { _, keyCode, event ->
                    if (event.action == android.view.KeyEvent.ACTION_DOWN) {
                        when (keyCode) {
                            android.view.KeyEvent.KEYCODE_MENU,
                            android.view.KeyEvent.KEYCODE_BUTTON_START,
                            android.view.KeyEvent.KEYCODE_BUTTON_SELECT,
                            android.view.KeyEvent.KEYCODE_INFO -> {
                                showSettings = !showSettings
                                true
                            }
                            android.view.KeyEvent.KEYCODE_BACK -> {
                                if (showSettings) {
                                    showSettings = false
                                    true
                                } else {
                                    false
                                }
                            }
                            else -> false
                        }
                    } else {
                        false
                    }
                }
            }
        }
    }
}

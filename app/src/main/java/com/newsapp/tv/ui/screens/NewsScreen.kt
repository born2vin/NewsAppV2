package com.newsapp.tv.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Text
import com.newsapp.tv.data.model.NewsCategory
import com.newsapp.tv.ui.NewsUiState
import kotlinx.coroutines.delay

// Modern 2025 UI trend colors - carefully curated palette
val modernBackgroundColors = listOf(
    Color(0xFF0F172A), // Slate 900 - Modern dark
    Color(0xFF1E293B), // Slate 800
    Color(0xFF334155), // Slate 700
    Color(0xFF475569), // Slate 600
    Color(0xFF0369A1), // Sky 700 - Modern blue
    Color(0xFF0891B2), // Cyan 600
    Color(0xFF059669), // Emerald 600
    Color(0xFF10B981), // Emerald 500
    Color(0xFFF59E0B), // Amber 500
    Color(0xFFEF4444), // Red 500
    Color(0xFF8B5CF6), // Violet 500
    Color(0xFFEC4899)  // Pink 500
)

@OptIn(ExperimentalTvMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun NewsScreen(
    uiState: NewsUiState,
    onNextNews: () -> Unit,
    onPreviousNews: () -> Unit,
    modifier: Modifier = Modifier
) { // Helper function to get a modern background color based on news category
    fun getModernBackgroundColor(index: Int, category: NewsCategory?): Color {
        // Simple logic: cycle through colors, or use category-specific if defined
        // More sophisticated logic could be implemented here (e.g., hash-based)
        return when (category) {
            NewsCategory.TECH -> modernBackgroundColors[4] // Sky 700
            NewsCategory.SPORTS -> modernBackgroundColors[6]     // Emerald 600
            NewsCategory.BUSINESS -> modernBackgroundColors[2]   // Slate 700
            NewsCategory.TOP_NEWS -> modernBackgroundColors[8]   // Red 500
            else -> modernBackgroundColors[index % modernBackgroundColors.size]
        }
    }

    // Helper: pick a random color, avoiding repetition
    fun getNewColor(current: Color, palette: List<Color>): Color {
        return palette.filterNot { it == current }.random()
    }

    // Holds the current target background color
    var backgroundColorTarget by remember(uiState.currentNews?.category) {
        mutableStateOf(
            getModernBackgroundColor(1, uiState.currentNews?.category)
        )
    }

    // Smooth animated background color
    val backgroundColor by animateColorAsState(
        targetValue = backgroundColorTarget,
        animationSpec = tween(4000, easing = FastOutSlowInEasing),
        label = "backgroundColor"
    )

    // Dynamic text color for contrast
    val textColor = if (
        (0.299 * backgroundColor.red +
                0.587 * backgroundColor.green +
                0.114 * backgroundColor.blue) > 0.5
    ) Color.Black else Color.White

    // Automatically rotate background colors randomly
    LaunchedEffect(Unit) {
        while (true) {
            delay(4000)
            backgroundColorTarget = getNewColor(backgroundColorTarget, modernBackgroundColors)
        }
    }

    // Automatically cycle news
    LaunchedEffect(Unit) {
        while (true) {
            delay(10000L)
            onNextNews()
        }
    }

    // Also use headlineDuration if available
    LaunchedEffect(uiState.currentNews, uiState.isAnimationPaused) {
        if (!uiState.isAnimationPaused && uiState.currentNews != null) {
            delay(uiState.headlineDuration * 1000L)
            onNextNews()
        }
    }

    // UI container
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .animateContentSize(),
        contentAlignment = Alignment.Center
    ) {
        // News content area
        Column(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .padding(horizontal = 32.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedContent(
                targetState = uiState.currentNews,
                transitionSpec = {
                    slideInHorizontally { it } + fadeIn() with
                            slideOutHorizontally { -it } + fadeOut()
                },
                label = "newsContent"
            ) { news ->
                if (news != null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = news.title,
                            style = TextStyle(
                                fontSize = 42.sp,
                                fontWeight = FontWeight.W600,
                                lineHeight = 52.sp,
                                letterSpacing = 0.15.sp
                            ),
                            color = textColor,
                            textAlign = TextAlign.Center,
                            maxLines = 4,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 24.dp)
                        )

                        news.description?.takeIf { it.isNotBlank() }?.let {
                            Text(
                                text = it,
                                style = TextStyle(
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.W400,
                                    lineHeight = 32.sp,
                                    letterSpacing = 0.1.sp
                                ),
                                color = textColor.copy(alpha = 0.9f),
                                textAlign = TextAlign.Center,
                                maxLines = 6,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp)
                            )
                        }
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Loading news...",
                            style = TextStyle(fontSize = 36.sp, fontWeight = FontWeight.W500),
                            color = textColor,
                            textAlign = TextAlign.Center
                        )
                        if (uiState.isLoading) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Please wait",
                                style = TextStyle(fontSize = 18.sp),
                                color = textColor.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Show number of news stories
            if (uiState.allNewsItems.isNotEmpty()) {
                Text(
                    text = "${uiState.allNewsItems.size} stories ready",
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.W300,
                        letterSpacing = 0.5.sp
                    ),
                    color = textColor.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 32.dp)
                )
            }
        }
    }
}


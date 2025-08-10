package com.newsapp.tv.utils;

/**
 * Utility class for managing RSS feeds
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0010J0\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0086@\u00a2\u0006\u0002\u0010\u0014J8\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\"\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u001d\u00a8\u0006 "}, d2 = {"Lcom/newsapp/tv/utils/RssFeedManager;", "", "()V", "addFeedsFromUrls", "Lkotlin/Pair;", "", "repository", "Lcom/newsapp/tv/data/repository/NewsRepository;", "urls", "", "", "category", "Lcom/newsapp/tv/data/model/NewsCategory;", "region", "Lcom/newsapp/tv/data/model/NewsRegion;", "priorityRank", "(Lcom/newsapp/tv/data/repository/NewsRepository;Ljava/util/List;Lcom/newsapp/tv/data/model/NewsCategory;Lcom/newsapp/tv/data/model/NewsRegion;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addMultipleFeeds", "feeds", "Lcom/newsapp/tv/data/model/RssFeed;", "(Lcom/newsapp/tv/data/repository/NewsRepository;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSingleFeed", "", "url", "(Lcom/newsapp/tv/data/repository/NewsRepository;Ljava/lang/String;Lcom/newsapp/tv/data/model/NewsCategory;Lcom/newsapp/tv/data/model/NewsRegion;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feedExists", "(Lcom/newsapp/tv/data/repository/NewsRepository;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFeedStats", "", "(Lcom/newsapp/tv/data/repository/NewsRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFeed", "resetToDefaultFeeds", "app_release"})
public final class RssFeedManager {
    @org.jetbrains.annotations.NotNull()
    public static final com.newsapp.tv.utils.RssFeedManager INSTANCE = null;
    
    private RssFeedManager() {
        super();
    }
    
    /**
     * Add a single RSS feed to the database
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addSingleFeed(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsCategory category, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsRegion region, int priorityRank, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    /**
     * Add multiple RSS feeds at once
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addMultipleFeeds(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    java.util.List<com.newsapp.tv.data.model.RssFeed> feeds, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, java.lang.Integer>> $completion) {
        return null;
    }
    
    /**
     * Add feeds from a list of URLs with specified category and region
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addFeedsFromUrls(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> urls, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsCategory category, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsRegion region, int priorityRank, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, java.lang.Integer>> $completion) {
        return null;
    }
    
    /**
     * Reset to default RSS feeds (clears existing and adds defaults)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resetToDefaultFeeds(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, java.lang.Integer>> $completion) {
        return null;
    }
    
    /**
     * Get current feed statistics
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFeedStats(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.Integer>> $completion) {
        return null;
    }
    
    /**
     * Check if a feed URL already exists
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object feedExists(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    /**
     * Remove a feed by URL
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeFeed(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository, @org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
}
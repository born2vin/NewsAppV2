package com.newsapp.tv.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00130\u0012J\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00130\u0012J.\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00130\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J.\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00130\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0012J\u001e\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010\'J\u0016\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010*J\u0016\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2 = {"Lcom/newsapp/tv/data/repository/NewsRepository;", "", "rssFeedDao", "Lcom/newsapp/tv/data/db/RssFeedDao;", "newsItemDao", "Lcom/newsapp/tv/data/db/NewsItemDao;", "userPreferencesDao", "Lcom/newsapp/tv/data/db/UserPreferencesDao;", "(Lcom/newsapp/tv/data/db/RssFeedDao;Lcom/newsapp/tv/data/db/NewsItemDao;Lcom/newsapp/tv/data/db/UserPreferencesDao;)V", "addFeed", "", "feed", "Lcom/newsapp/tv/data/model/RssFeed;", "(Lcom/newsapp/tv/data/model/RssFeed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllFeeds", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAndSaveNews", "getAllFeeds", "Lkotlinx/coroutines/flow/Flow;", "", "getAllNews", "Lcom/newsapp/tv/data/model/NewsItem;", "getFilteredFeeds", "categories", "", "Lcom/newsapp/tv/data/model/NewsCategory;", "regions", "Lcom/newsapp/tv/data/model/NewsRegion;", "getFilteredNews", "getUserPreferences", "Lcom/newsapp/tv/data/model/UserPreferences;", "markNewsAsRead", "newsId", "", "isRead", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFeed", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAnimationPause", "isPaused", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDarkMode", "isDarkMode", "updateUserPreferences", "preferences", "(Lcom/newsapp/tv/data/model/UserPreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class NewsRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.newsapp.tv.data.db.RssFeedDao rssFeedDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.newsapp.tv.data.db.NewsItemDao newsItemDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.newsapp.tv.data.db.UserPreferencesDao userPreferencesDao = null;
    
    @javax.inject.Inject()
    public NewsRepository(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.db.RssFeedDao rssFeedDao, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.db.NewsItemDao newsItemDao, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.db.UserPreferencesDao userPreferencesDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.RssFeed>> getAllFeeds() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.RssFeed>> getFilteredFeeds(@org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> categories, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> regions) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addFeed(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.RssFeed feed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeFeed(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.RssFeed feed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeFeed(@org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object clearAllFeeds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.NewsItem>> getAllNews() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.NewsItem>> getFilteredNews(@org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> categories, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> regions) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchAndSaveNews(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.RssFeed feed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markNewsAsRead(@org.jetbrains.annotations.NotNull()
    java.lang.String newsId, boolean isRead, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.newsapp.tv.data.model.UserPreferences> getUserPreferences() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateUserPreferences(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.UserPreferences preferences, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateDarkMode(boolean isDarkMode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateAnimationPause(boolean isPaused, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}
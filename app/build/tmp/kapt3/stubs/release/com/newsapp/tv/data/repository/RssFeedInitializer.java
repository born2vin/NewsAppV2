package com.newsapp.tv.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\rR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000f"}, d2 = {"Lcom/newsapp/tv/data/repository/RssFeedInitializer;", "", "()V", "defaultRssFeeds", "", "Lcom/newsapp/tv/data/model/RssFeed;", "getDefaultRssFeeds", "()Ljava/util/List;", "getFeedsByCategory", "category", "Lcom/newsapp/tv/data/model/NewsCategory;", "getFeedsByCategoryAndRegion", "region", "Lcom/newsapp/tv/data/model/NewsRegion;", "getFeedsByRegion", "app_release"})
public final class RssFeedInitializer {
    
    /**
     * Pre-configured RSS feeds organized by category and region
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.newsapp.tv.data.model.RssFeed> defaultRssFeeds = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.newsapp.tv.data.repository.RssFeedInitializer INSTANCE = null;
    
    private RssFeedInitializer() {
        super();
    }
    
    /**
     * Pre-configured RSS feeds organized by category and region
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.newsapp.tv.data.model.RssFeed> getDefaultRssFeeds() {
        return null;
    }
    
    /**
     * Get feeds by category
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.newsapp.tv.data.model.RssFeed> getFeedsByCategory(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsCategory category) {
        return null;
    }
    
    /**
     * Get feeds by region
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.newsapp.tv.data.model.RssFeed> getFeedsByRegion(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsRegion region) {
        return null;
    }
    
    /**
     * Get feeds by category and region
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.newsapp.tv.data.model.RssFeed> getFeedsByCategoryAndRegion(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsCategory category, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsRegion region) {
        return null;
    }
}
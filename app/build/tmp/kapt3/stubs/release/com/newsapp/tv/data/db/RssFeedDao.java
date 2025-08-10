package com.newsapp.tv.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f0\u000eH\'J0\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012H\'J\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\u0017"}, d2 = {"Lcom/newsapp/tv/data/db/RssFeedDao;", "", "clearAllFeeds", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFeed", "feed", "Lcom/newsapp/tv/data/model/RssFeed;", "(Lcom/newsapp/tv/data/model/RssFeed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFeedByUrl", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFeeds", "Lkotlinx/coroutines/flow/Flow;", "", "getFilteredFeeds", "categories", "", "Lcom/newsapp/tv/data/model/NewsCategory;", "regions", "Lcom/newsapp/tv/data/model/NewsRegion;", "insertFeed", "app_release"})
@androidx.room.Dao()
public abstract interface RssFeedDao {
    
    @androidx.room.Query(value = "SELECT * FROM rss_feeds ORDER BY priorityRank DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.RssFeed>> getAllFeeds();
    
    @androidx.room.Query(value = "SELECT * FROM rss_feeds WHERE category IN (:categories) AND region IN (:regions) ORDER BY priorityRank DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.RssFeed>> getFilteredFeeds(@org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> categories, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> regions);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertFeed(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.RssFeed feed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteFeed(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.RssFeed feed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM rss_feeds WHERE url = :url")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteFeedByUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM rss_feeds")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearAllFeeds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}
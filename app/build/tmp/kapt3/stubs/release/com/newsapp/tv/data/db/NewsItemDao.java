package com.newsapp.tv.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\'J0\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\'J\u001c\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c"}, d2 = {"Lcom/newsapp/tv/data/db/NewsItemDao;", "", "deleteOldNews", "", "timestamp", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllNews", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/newsapp/tv/data/model/NewsItem;", "getFilteredNews", "categories", "", "Lcom/newsapp/tv/data/model/NewsCategory;", "regions", "Lcom/newsapp/tv/data/model/NewsRegion;", "insertAllNews", "news", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertNews", "(Lcom/newsapp/tv/data/model/NewsItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReadStatus", "newsId", "", "isRead", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
@androidx.room.Dao()
public abstract interface NewsItemDao {
    
    @androidx.room.Query(value = "SELECT * FROM news_items ORDER BY publishDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.NewsItem>> getAllNews();
    
    @androidx.room.Query(value = "SELECT * FROM news_items WHERE category IN (:categories) AND region IN (:regions) ORDER BY publishDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.newsapp.tv.data.model.NewsItem>> getFilteredNews(@org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> categories, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> regions);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertNews(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsItem news, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAllNews(@org.jetbrains.annotations.NotNull()
    java.util.List<com.newsapp.tv.data.model.NewsItem> news, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM news_items WHERE publishDate < :timestamp")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteOldNews(long timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE news_items SET isRead = :isRead WHERE id = :newsId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateReadStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String newsId, boolean isRead, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}
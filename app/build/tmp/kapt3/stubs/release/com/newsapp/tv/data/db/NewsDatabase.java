package com.newsapp.tv.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\n"}, d2 = {"Lcom/newsapp/tv/data/db/NewsDatabase;", "Landroidx/room/RoomDatabase;", "()V", "newsItemDao", "Lcom/newsapp/tv/data/db/NewsItemDao;", "rssFeedDao", "Lcom/newsapp/tv/data/db/RssFeedDao;", "userPreferencesDao", "Lcom/newsapp/tv/data/db/UserPreferencesDao;", "Companion", "app_release"})
@androidx.room.Database(entities = {com.newsapp.tv.data.model.RssFeed.class, com.newsapp.tv.data.model.NewsItem.class, com.newsapp.tv.data.model.UserPreferences.class}, version = 1, exportSchema = false)
@androidx.room.TypeConverters(value = {com.newsapp.tv.data.db.Converters.class})
public abstract class NewsDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.newsapp.tv.data.db.NewsDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    public static final com.newsapp.tv.data.db.NewsDatabase.Companion Companion = null;
    
    public NewsDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.newsapp.tv.data.db.RssFeedDao rssFeedDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.newsapp.tv.data.db.NewsItemDao newsItemDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.newsapp.tv.data.db.UserPreferencesDao userPreferencesDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/newsapp/tv/data/db/NewsDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/newsapp/tv/data/db/NewsDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.newsapp.tv.data.db.NewsDatabase getDatabase(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}
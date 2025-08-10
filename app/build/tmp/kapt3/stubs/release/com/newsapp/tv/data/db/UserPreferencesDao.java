package com.newsapp.tv.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\'J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000f"}, d2 = {"Lcom/newsapp/tv/data/db/UserPreferencesDao;", "", "getUserPreferences", "Lkotlinx/coroutines/flow/Flow;", "Lcom/newsapp/tv/data/model/UserPreferences;", "insertUserPreferences", "", "preferences", "(Lcom/newsapp/tv/data/model/UserPreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAnimationPause", "isPaused", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDarkMode", "isDarkMode", "app_release"})
@androidx.room.Dao()
public abstract interface UserPreferencesDao {
    
    @androidx.room.Query(value = "SELECT * FROM user_preferences WHERE id = 1")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.newsapp.tv.data.model.UserPreferences> getUserPreferences();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUserPreferences(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.UserPreferences preferences, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE user_preferences SET isDarkMode = :isDarkMode WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateDarkMode(boolean isDarkMode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE user_preferences SET isAnimationPaused = :isPaused WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateAnimationPause(boolean isPaused, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}
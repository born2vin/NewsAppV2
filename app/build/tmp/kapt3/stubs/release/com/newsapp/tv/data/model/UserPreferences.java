package com.newsapp.tv.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u000bH\u00c6\u0003JQ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013\u00a8\u0006!"}, d2 = {"Lcom/newsapp/tv/data/model/UserPreferences;", "", "id", "", "selectedCategories", "", "Lcom/newsapp/tv/data/model/NewsCategory;", "selectedRegions", "Lcom/newsapp/tv/data/model/NewsRegion;", "headlineDuration", "isDarkMode", "", "isAnimationPaused", "(ILjava/util/Set;Ljava/util/Set;IZZ)V", "getHeadlineDuration", "()I", "getId", "()Z", "getSelectedCategories", "()Ljava/util/Set;", "getSelectedRegions", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_release"})
@androidx.room.Entity(tableName = "user_preferences")
public final class UserPreferences {
    @androidx.room.PrimaryKey()
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<com.newsapp.tv.data.model.NewsCategory> selectedCategories = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<com.newsapp.tv.data.model.NewsRegion> selectedRegions = null;
    private final int headlineDuration = 0;
    private final boolean isDarkMode = false;
    private final boolean isAnimationPaused = false;
    
    public UserPreferences(int id, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> selectedCategories, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> selectedRegions, int headlineDuration, boolean isDarkMode, boolean isAnimationPaused) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<com.newsapp.tv.data.model.NewsCategory> getSelectedCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<com.newsapp.tv.data.model.NewsRegion> getSelectedRegions() {
        return null;
    }
    
    public final int getHeadlineDuration() {
        return 0;
    }
    
    public final boolean isDarkMode() {
        return false;
    }
    
    public final boolean isAnimationPaused() {
        return false;
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<com.newsapp.tv.data.model.NewsCategory> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<com.newsapp.tv.data.model.NewsRegion> component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.newsapp.tv.data.model.UserPreferences copy(int id, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> selectedCategories, @org.jetbrains.annotations.NotNull()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> selectedRegions, int headlineDuration, boolean isDarkMode, boolean isAnimationPaused) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
package com.newsapp.tv.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0015J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\u0006\u0010 \u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\u0015J\u001c\u0010\"\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\fH\u0082@\u00a2\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0015H\u0002J\u0006\u0010\'\u001a\u00020\u0015J\u0006\u0010(\u001a\u00020\u0015JG\u0010)\u001a\u00020\u00152\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010+2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u00a2\u0006\u0002\u00100R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u00061"}, d2 = {"Lcom/newsapp/tv/ui/NewsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/newsapp/tv/data/repository/NewsRepository;", "(Lcom/newsapp/tv/data/repository/NewsRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/newsapp/tv/ui/NewsUiState;", "currentNewsIndex", "", "currentRandomIndex", "newsItems", "", "Lcom/newsapp/tv/data/model/NewsItem;", "randomIndices", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addDefaultFeeds", "", "addRssFeed", "url", "", "category", "Lcom/newsapp/tv/data/model/NewsCategory;", "region", "Lcom/newsapp/tv/data/model/NewsRegion;", "forceRefreshNews", "generateRandomIndices", "loadUserPreferences", "nextNews", "previousNews", "processFeedsAndLoadNews", "feeds", "Lcom/newsapp/tv/data/model/RssFeed;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshNews", "toggleAnimationPause", "toggleDarkMode", "updatePreferences", "categories", "", "regions", "headlineDuration", "isDarkMode", "", "(Ljava/util/Set;Ljava/util/Set;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class NewsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.newsapp.tv.data.repository.NewsRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.newsapp.tv.ui.NewsUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.newsapp.tv.ui.NewsUiState> uiState = null;
    private int currentNewsIndex = 0;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.newsapp.tv.data.model.NewsItem> newsItems;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<java.lang.Integer> randomIndices;
    private int currentRandomIndex = 0;
    
    @javax.inject.Inject()
    public NewsViewModel(@org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.repository.NewsRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.newsapp.tv.ui.NewsUiState> getUiState() {
        return null;
    }
    
    private final void addDefaultFeeds() {
    }
    
    private final void loadUserPreferences() {
    }
    
    private final void refreshNews() {
    }
    
    private final java.lang.Object processFeedsAndLoadNews(java.util.List<com.newsapp.tv.data.model.RssFeed> feeds, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final void generateRandomIndices() {
    }
    
    public final void nextNews() {
    }
    
    public final void previousNews() {
    }
    
    public final void updatePreferences(@org.jetbrains.annotations.Nullable()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsCategory> categories, @org.jetbrains.annotations.Nullable()
    java.util.Set<? extends com.newsapp.tv.data.model.NewsRegion> regions, @org.jetbrains.annotations.Nullable()
    java.lang.Integer headlineDuration, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean isDarkMode) {
    }
    
    public final void toggleAnimationPause() {
    }
    
    public final void toggleDarkMode() {
    }
    
    public final void addRssFeed(@org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsCategory category, @org.jetbrains.annotations.NotNull()
    com.newsapp.tv.data.model.NewsRegion region) {
    }
    
    public final void forceRefreshNews() {
    }
}
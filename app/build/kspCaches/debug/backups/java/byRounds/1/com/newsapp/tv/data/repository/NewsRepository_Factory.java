package com.newsapp.tv.data.repository;

import com.newsapp.tv.data.db.NewsItemDao;
import com.newsapp.tv.data.db.RssFeedDao;
import com.newsapp.tv.data.db.UserPreferencesDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class NewsRepository_Factory implements Factory<NewsRepository> {
  private final Provider<RssFeedDao> rssFeedDaoProvider;

  private final Provider<NewsItemDao> newsItemDaoProvider;

  private final Provider<UserPreferencesDao> userPreferencesDaoProvider;

  public NewsRepository_Factory(Provider<RssFeedDao> rssFeedDaoProvider,
      Provider<NewsItemDao> newsItemDaoProvider,
      Provider<UserPreferencesDao> userPreferencesDaoProvider) {
    this.rssFeedDaoProvider = rssFeedDaoProvider;
    this.newsItemDaoProvider = newsItemDaoProvider;
    this.userPreferencesDaoProvider = userPreferencesDaoProvider;
  }

  @Override
  public NewsRepository get() {
    return newInstance(rssFeedDaoProvider.get(), newsItemDaoProvider.get(), userPreferencesDaoProvider.get());
  }

  public static NewsRepository_Factory create(Provider<RssFeedDao> rssFeedDaoProvider,
      Provider<NewsItemDao> newsItemDaoProvider,
      Provider<UserPreferencesDao> userPreferencesDaoProvider) {
    return new NewsRepository_Factory(rssFeedDaoProvider, newsItemDaoProvider, userPreferencesDaoProvider);
  }

  public static NewsRepository newInstance(RssFeedDao rssFeedDao, NewsItemDao newsItemDao,
      UserPreferencesDao userPreferencesDao) {
    return new NewsRepository(rssFeedDao, newsItemDao, userPreferencesDao);
  }
}

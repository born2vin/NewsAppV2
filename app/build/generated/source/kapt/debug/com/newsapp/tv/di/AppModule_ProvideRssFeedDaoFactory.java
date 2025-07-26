package com.newsapp.tv.di;

import com.newsapp.tv.data.db.NewsDatabase;
import com.newsapp.tv.data.db.RssFeedDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
    "KotlinInternalInJava"
})
public final class AppModule_ProvideRssFeedDaoFactory implements Factory<RssFeedDao> {
  private final Provider<NewsDatabase> dbProvider;

  public AppModule_ProvideRssFeedDaoFactory(Provider<NewsDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public RssFeedDao get() {
    return provideRssFeedDao(dbProvider.get());
  }

  public static AppModule_ProvideRssFeedDaoFactory create(Provider<NewsDatabase> dbProvider) {
    return new AppModule_ProvideRssFeedDaoFactory(dbProvider);
  }

  public static RssFeedDao provideRssFeedDao(NewsDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRssFeedDao(db));
  }
}

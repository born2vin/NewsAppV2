package com.newsapp.tv.di;

import com.newsapp.tv.data.db.NewsDatabase;
import com.newsapp.tv.data.db.NewsItemDao;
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
public final class AppModule_ProvideNewsItemDaoFactory implements Factory<NewsItemDao> {
  private final Provider<NewsDatabase> dbProvider;

  public AppModule_ProvideNewsItemDaoFactory(Provider<NewsDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public NewsItemDao get() {
    return provideNewsItemDao(dbProvider.get());
  }

  public static AppModule_ProvideNewsItemDaoFactory create(Provider<NewsDatabase> dbProvider) {
    return new AppModule_ProvideNewsItemDaoFactory(dbProvider);
  }

  public static NewsItemDao provideNewsItemDao(NewsDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNewsItemDao(db));
  }
}

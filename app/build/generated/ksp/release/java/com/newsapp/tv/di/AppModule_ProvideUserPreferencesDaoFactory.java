package com.newsapp.tv.di;

import com.newsapp.tv.data.db.NewsDatabase;
import com.newsapp.tv.data.db.UserPreferencesDao;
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
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideUserPreferencesDaoFactory implements Factory<UserPreferencesDao> {
  private final AppModule module;

  private final Provider<NewsDatabase> dbProvider;

  public AppModule_ProvideUserPreferencesDaoFactory(AppModule module,
      Provider<NewsDatabase> dbProvider) {
    this.module = module;
    this.dbProvider = dbProvider;
  }

  @Override
  public UserPreferencesDao get() {
    return provideUserPreferencesDao(module, dbProvider.get());
  }

  public static AppModule_ProvideUserPreferencesDaoFactory create(AppModule module,
      Provider<NewsDatabase> dbProvider) {
    return new AppModule_ProvideUserPreferencesDaoFactory(module, dbProvider);
  }

  public static UserPreferencesDao provideUserPreferencesDao(AppModule instance, NewsDatabase db) {
    return Preconditions.checkNotNullFromProvides(instance.provideUserPreferencesDao(db));
  }
}

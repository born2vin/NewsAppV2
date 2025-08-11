package com.newsapp.tv.di;

import android.content.Context;
import com.newsapp.tv.data.db.NewsDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideNewsDatabaseFactory implements Factory<NewsDatabase> {
  private final AppModule module;

  private final Provider<Context> contextProvider;

  public AppModule_ProvideNewsDatabaseFactory(AppModule module, Provider<Context> contextProvider) {
    this.module = module;
    this.contextProvider = contextProvider;
  }

  @Override
  public NewsDatabase get() {
    return provideNewsDatabase(module, contextProvider.get());
  }

  public static AppModule_ProvideNewsDatabaseFactory create(AppModule module,
      Provider<Context> contextProvider) {
    return new AppModule_ProvideNewsDatabaseFactory(module, contextProvider);
  }

  public static NewsDatabase provideNewsDatabase(AppModule instance, Context context) {
    return Preconditions.checkNotNullFromProvides(instance.provideNewsDatabase(context));
  }
}

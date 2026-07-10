package com.packersmovers.app.data.repository;

import com.packersmovers.app.data.remote.ApiService;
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
public final class MoverRepository_Factory implements Factory<MoverRepository> {
  private final Provider<ApiService> apiProvider;

  public MoverRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public MoverRepository get() {
    return newInstance(apiProvider.get());
  }

  public static MoverRepository_Factory create(Provider<ApiService> apiProvider) {
    return new MoverRepository_Factory(apiProvider);
  }

  public static MoverRepository newInstance(ApiService api) {
    return new MoverRepository(api);
  }
}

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
public final class BookingRepository_Factory implements Factory<BookingRepository> {
  private final Provider<ApiService> apiProvider;

  public BookingRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public BookingRepository get() {
    return newInstance(apiProvider.get());
  }

  public static BookingRepository_Factory create(Provider<ApiService> apiProvider) {
    return new BookingRepository_Factory(apiProvider);
  }

  public static BookingRepository newInstance(ApiService api) {
    return new BookingRepository(api);
  }
}

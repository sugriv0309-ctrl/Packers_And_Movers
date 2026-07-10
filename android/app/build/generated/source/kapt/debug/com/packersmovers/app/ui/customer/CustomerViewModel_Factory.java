package com.packersmovers.app.ui.customer;

import com.packersmovers.app.data.repository.AuthRepository;
import com.packersmovers.app.data.repository.BookingRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class CustomerViewModel_Factory implements Factory<CustomerViewModel> {
  private final Provider<BookingRepository> bookingRepoProvider;

  private final Provider<AuthRepository> authRepoProvider;

  public CustomerViewModel_Factory(Provider<BookingRepository> bookingRepoProvider,
      Provider<AuthRepository> authRepoProvider) {
    this.bookingRepoProvider = bookingRepoProvider;
    this.authRepoProvider = authRepoProvider;
  }

  @Override
  public CustomerViewModel get() {
    return newInstance(bookingRepoProvider.get(), authRepoProvider.get());
  }

  public static CustomerViewModel_Factory create(Provider<BookingRepository> bookingRepoProvider,
      Provider<AuthRepository> authRepoProvider) {
    return new CustomerViewModel_Factory(bookingRepoProvider, authRepoProvider);
  }

  public static CustomerViewModel newInstance(BookingRepository bookingRepo,
      AuthRepository authRepo) {
    return new CustomerViewModel(bookingRepo, authRepo);
  }
}

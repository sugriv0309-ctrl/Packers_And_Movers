package com.packersmovers.app.ui.customer;

import androidx.lifecycle.SavedStateHandle;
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
public final class BookingDetailViewModel_Factory implements Factory<BookingDetailViewModel> {
  private final Provider<BookingRepository> repoProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public BookingDetailViewModel_Factory(Provider<BookingRepository> repoProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repoProvider = repoProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public BookingDetailViewModel get() {
    return newInstance(repoProvider.get(), savedStateHandleProvider.get());
  }

  public static BookingDetailViewModel_Factory create(Provider<BookingRepository> repoProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new BookingDetailViewModel_Factory(repoProvider, savedStateHandleProvider);
  }

  public static BookingDetailViewModel newInstance(BookingRepository repo,
      SavedStateHandle savedStateHandle) {
    return new BookingDetailViewModel(repo, savedStateHandle);
  }
}

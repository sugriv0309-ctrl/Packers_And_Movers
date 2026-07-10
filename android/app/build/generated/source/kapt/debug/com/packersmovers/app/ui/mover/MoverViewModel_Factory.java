package com.packersmovers.app.ui.mover;

import com.packersmovers.app.data.repository.AuthRepository;
import com.packersmovers.app.data.repository.MoverRepository;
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
public final class MoverViewModel_Factory implements Factory<MoverViewModel> {
  private final Provider<MoverRepository> repoProvider;

  private final Provider<AuthRepository> authRepoProvider;

  public MoverViewModel_Factory(Provider<MoverRepository> repoProvider,
      Provider<AuthRepository> authRepoProvider) {
    this.repoProvider = repoProvider;
    this.authRepoProvider = authRepoProvider;
  }

  @Override
  public MoverViewModel get() {
    return newInstance(repoProvider.get(), authRepoProvider.get());
  }

  public static MoverViewModel_Factory create(Provider<MoverRepository> repoProvider,
      Provider<AuthRepository> authRepoProvider) {
    return new MoverViewModel_Factory(repoProvider, authRepoProvider);
  }

  public static MoverViewModel newInstance(MoverRepository repo, AuthRepository authRepo) {
    return new MoverViewModel(repo, authRepo);
  }
}

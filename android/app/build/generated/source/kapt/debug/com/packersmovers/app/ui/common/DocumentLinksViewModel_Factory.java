package com.packersmovers.app.ui.common;

import com.packersmovers.app.data.local.SessionManager;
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
public final class DocumentLinksViewModel_Factory implements Factory<DocumentLinksViewModel> {
  private final Provider<SessionManager> sessionManagerProvider;

  public DocumentLinksViewModel_Factory(Provider<SessionManager> sessionManagerProvider) {
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public DocumentLinksViewModel get() {
    return newInstance(sessionManagerProvider.get());
  }

  public static DocumentLinksViewModel_Factory create(
      Provider<SessionManager> sessionManagerProvider) {
    return new DocumentLinksViewModel_Factory(sessionManagerProvider);
  }

  public static DocumentLinksViewModel newInstance(SessionManager sessionManager) {
    return new DocumentLinksViewModel(sessionManager);
  }
}

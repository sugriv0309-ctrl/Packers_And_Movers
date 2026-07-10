package com.packersmovers.app.ui.common;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\" \u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"ALL_DOCS", "", "Lkotlin/Pair;", "", "DocumentDownloadRow", "", "bookingId", "docs", "viewModel", "Lcom/packersmovers/app/ui/common/DocumentLinksViewModel;", "app_debug"})
public final class DocumentDownloadRowKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> ALL_DOCS = null;
    
    /**
     * Row of "open in browser" links for a booking's printable documents. Auth is
     * passed as a ?token= query param (see backend authMiddleware) since a plain
     * browser Intent can't carry a custom Authorization header.
     */
    @androidx.compose.runtime.Composable()
    public static final void DocumentDownloadRow(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> docs, @org.jetbrains.annotations.NotNull()
    com.packersmovers.app.ui.common.DocumentLinksViewModel viewModel) {
    }
}
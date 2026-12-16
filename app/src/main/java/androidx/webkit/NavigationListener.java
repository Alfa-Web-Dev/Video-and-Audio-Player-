package androidx.webkit;

/* JADX INFO: loaded from: classes2.dex */
public interface NavigationListener {
    default void onFirstContentfulPaintMillis(Page r3, long r4) {
    }

    default void onLargestContentfulPaintMillis(Page r3, long r4) {
    }

    default void onNavigationCompleted(Navigation r3) {
    }

    default void onNavigationRedirected(Navigation r3) {
    }

    default void onNavigationStarted(Navigation r3) {
    }

    default void onPageDeleted(Page r3) {
    }

    default void onPageDomContentLoadedEvent(Page r3) {
    }

    default void onPageLoadEvent(Page r3) {
    }

    default void onPerformanceMarkMillis(Page r3, String r4, long r5) {
    }
}

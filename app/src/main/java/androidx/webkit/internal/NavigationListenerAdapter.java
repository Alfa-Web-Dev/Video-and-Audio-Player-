package androidx.webkit.internal;

import androidx.webkit.Navigation;
import androidx.webkit.NavigationListener;
import androidx.webkit.Page;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationListenerAdapter implements WebViewNavigationListenerBoundaryInterface {
    private static final String[] SUPPORTED_FEATURES = null;
    private final NavigationListener mImpl;

    static {
        SUPPORTED_FEATURES = new String[]{"WEB_VIEW_NAVIGATION_LISTENER_V1", "WEB_VIEW_NAVIGATION_LISTENER_V2"};
    }

    public NavigationListenerAdapter(NavigationListener r3) {
        this.mImpl = r3;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof NavigationListenerAdapter) == true) goto L8;
        return false;
    L8:
        return this.mImpl.equals(((NavigationListenerAdapter) r3).mImpl);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return SUPPORTED_FEATURES;
    }

    public int hashCode() {
        return this.mImpl.hashCode();
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    @Deprecated
    public void onFirstContentfulPaint(InvocationHandler r3, long r4) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onFirstContentfulPaintMillis(InvocationHandler r3, long r4) {
        this.mImpl.onFirstContentfulPaintMillis(Page.forInvocationHandler(r3), r4);
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onLargestContentfulPaintMillis(InvocationHandler r3, long r4) {
        this.mImpl.onLargestContentfulPaintMillis(Page.forInvocationHandler(r3), r4);
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onNavigationCompleted(InvocationHandler r3) {
        this.mImpl.onNavigationCompleted(Navigation.forInvocationHandler(r3));
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onNavigationRedirected(InvocationHandler r3) {
        this.mImpl.onNavigationRedirected(Navigation.forInvocationHandler(r3));
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onNavigationStarted(InvocationHandler r3) {
        this.mImpl.onNavigationStarted(Navigation.forInvocationHandler(r3));
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onPageDOMContentLoadedEventFired(InvocationHandler r3) {
        this.mImpl.onPageDomContentLoadedEvent(Page.forInvocationHandler(r3));
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onPageDeleted(InvocationHandler r3) {
        this.mImpl.onPageDeleted(Page.forInvocationHandler(r3));
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onPageLoadEventFired(InvocationHandler r3) {
        this.mImpl.onPageLoadEvent(Page.forInvocationHandler(r3));
    }

    @Override // org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface
    public void onPerformanceMarkMillis(InvocationHandler r3, String r4, long r5) {
        this.mImpl.onPerformanceMarkMillis(Page.forInvocationHandler(r3), r4, r5);
    }
}

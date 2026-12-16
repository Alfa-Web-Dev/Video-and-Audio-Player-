package org.chromium.support_lib_boundary;

import java.lang.reflect.InvocationHandler;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebViewNavigationListenerBoundaryInterface extends FeatureFlagHolderBoundaryInterface {
    void onFirstContentfulPaint(InvocationHandler r3, long r4);

    void onFirstContentfulPaintMillis(InvocationHandler r3, long r4);

    void onLargestContentfulPaintMillis(InvocationHandler r3, long r4);

    void onNavigationCompleted(InvocationHandler r3);

    void onNavigationRedirected(InvocationHandler r3);

    void onNavigationStarted(InvocationHandler r3);

    void onPageDOMContentLoadedEventFired(InvocationHandler r3);

    void onPageDeleted(InvocationHandler r3);

    void onPageLoadEventFired(InvocationHandler r3);

    void onPerformanceMarkMillis(InvocationHandler r3, String r4, long r5);
}

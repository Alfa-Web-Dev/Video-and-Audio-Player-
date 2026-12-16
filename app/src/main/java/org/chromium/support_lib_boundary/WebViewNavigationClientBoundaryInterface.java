package org.chromium.support_lib_boundary;

import java.lang.reflect.InvocationHandler;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface WebViewNavigationClientBoundaryInterface extends FeatureFlagHolderBoundaryInterface {
    void onFirstContentfulPaint(InvocationHandler r3);

    void onNavigationCompleted(InvocationHandler r3);

    void onNavigationRedirected(InvocationHandler r3);

    void onNavigationStarted(InvocationHandler r3);

    void onPageDOMContentLoadedEventFired(InvocationHandler r3);

    void onPageDeleted(InvocationHandler r3);

    void onPageLoadEventFired(InvocationHandler r3);
}

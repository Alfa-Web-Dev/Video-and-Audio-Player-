package org.chromium.support_lib_boundary;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebViewClientBoundaryInterface extends FeatureFlagHolderBoundaryInterface {
    void onPageCommitVisible(WebView r3, String r4);

    void onReceivedError(WebView r3, WebResourceRequest r4, InvocationHandler r5);

    void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5);

    void onSafeBrowsingHit(WebView r3, WebResourceRequest r4, int r5, InvocationHandler r6);

    boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4);
}

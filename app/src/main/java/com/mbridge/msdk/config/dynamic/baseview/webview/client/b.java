package com.mbridge.msdk.config.dynamic.baseview.webview.client;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.config.dynamic.baseview.webview.ComponentWebView;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.webview.listener.a f52721b;

    public b() {
        this.f52720a = "MBWebViewClient";
    }

    public void a(com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r3) {
        this.f52721b = r3;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        super.onPageFinished(r3, r4);
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r5 = this.f52721b;
        if (r5 == null) goto L6;
        r5.onPageFinished(r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        super.onPageStarted(r3, r4, r5);
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r6 = this.f52721b;
        if (r6 == null) goto L6;
        r6.onPageStarted(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        super.onReceivedError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        super.onReceivedSslError(r3, r4, r5);
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r6 = this.f52721b;
        if (r6 == null) goto L6;
        r6.onReceivedSslError(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r4, RenderProcessGoneDetail r5) {
        q0.b("MBWebViewClient", "WebView called onRenderProcessGone");
        if (r4 != null) goto L21;
    L15:
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r3 = this.f52721b;     // Catch: Throwable -> L7
        if (r3 == null) goto L18;
        r3.onRenderProcessGone(r4);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        q0.b("MBWebViewClient", th.getMessage());
        return true;
    L18:
        return true;
    L21:
        ViewGroup r6 = (ViewGroup) r4.getParent();     // Catch: Throwable -> L7
        if (r6 == null) goto L10;
        r6.removeView(r4);     // Catch: Throwable -> L7
    L10:
        if ((r4 instanceof ComponentWebView) == false) goto L14;
        ComponentWebView r7 = (ComponentWebView) r4;     // Catch: Throwable -> L7
        if (r7.isDestroyed() == true) goto L15;
        r7.destroy();     // Catch: Throwable -> L7
        goto L15
    L14:
        r4.destroy();     // Catch: Throwable -> L7
        goto L15
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r5 = this.f52721b;
        if (r5 == null) goto L7;
        return r5.shouldOverrideUrlLoading(r3, r4);
    L7:
        return super.shouldOverrideUrlLoading(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        super.onReceivedError(r3, r4, r5, r6);
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r7 = this.f52721b;
        if (r7 == null) goto L6;
        r7.onReceivedError(r3, r4, r5, r6);
        return;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r5 = this.f52721b;
        if (r5 == null) goto L7;
        return r5.shouldOverrideUrlLoading(r3, r4.getUrl().toString());
    L7:
        return super.shouldOverrideUrlLoading(r3, r4);
    }
}

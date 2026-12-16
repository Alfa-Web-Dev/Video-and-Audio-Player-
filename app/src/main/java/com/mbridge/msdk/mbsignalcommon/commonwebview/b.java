package com.mbridge.msdk.mbsignalcommon.commonwebview;

import ads_mobile_sdk.hj4;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<WebViewClient> f54924a;

    public b() {
        this.f54924a = new CopyOnWriteArrayList();
    }

    public void a(WebViewClient r3) {
        this.f54924a.add(r3);
    }

    public void b(WebViewClient r3) {
        this.f54924a.remove(r3);
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView r3, String r4, boolean r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().doUpdateVisitedHistory(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView r3, Message r4, Message r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onFormResubmission(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView r3, String r4) {
        Iterator<WebViewClient> r5 = this.f54924a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onLoadResource(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView r3, String r4) {
        Iterator<WebViewClient> r5 = this.f54924a.iterator();     // Catch: Exception -> L7
    L4:
        if (r5.hasNext() == false) goto L9;
        r5.next().onPageCommitVisible(r3, r4);     // Catch: Exception -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        Iterator<WebViewClient> r5 = this.f54924a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onPageFinished(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onPageStarted(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView r3, ClientCertRequest r4) {
        Iterator<WebViewClient> r5 = this.f54924a.iterator();     // Catch: Exception -> L7
    L4:
        if (r5.hasNext() == false) goto L9;
        r5.next().onReceivedClientCertRequest(r3, r4);     // Catch: Exception -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        Iterator<WebViewClient> r7 = this.f54924a.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r7.next().onReceivedError(r3, r4, r5, r6);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView r3, HttpAuthHandler r4, String r5, String r6) {
        Iterator<WebViewClient> r7 = this.f54924a.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r7.next().onReceivedHttpAuthRequest(r3, r4, r5, r6);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();     // Catch: Exception -> L7
    L4:
        if (r6.hasNext() == false) goto L9;
        r6.next().onReceivedHttpError(r3, r4, r5);     // Catch: Exception -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView r3, String r4, String r5, String r6) {
        Iterator<WebViewClient> r7 = this.f54924a.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r7.next().onReceivedLoginRequest(r3, r4, r5, r6);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onReceivedSslError(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        if (r3 != null) goto L16;
    L15:
        return true;
    L16:
        ViewGroup r5 = (ViewGroup) r3.getParent();     // Catch: Throwable -> L7
        if (r5 == null) goto L10;
        r5.removeView(r3);     // Catch: Throwable -> L7
    L10:
        if ((r3 instanceof WindVaneWebView) == false) goto L12;
        ((WindVaneWebView) r3).release();     // Catch: Throwable -> L7
        goto L15
    L12:
        r3.destroy();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        q0.b("CommonWebViewClient", th.getMessage());
        goto L15
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView r3, WebResourceRequest r4, int r5, SafeBrowsingResponse r6) {
    L9:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
        return;
    L3:
        if (Build.VERSION.SDK_INT < 27) goto L11;
        Iterator<WebViewClient> r7 = this.f54924a.iterator();     // Catch: Exception -> L9
    L6:
        if (r7.hasNext() == false) goto L18;
        hj4.a(r7.next(), r3, r4, r5, r6);     // Catch: Exception -> L9
        goto L6
    L18:
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView r3, float r4, float r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onScaleChanged(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    public void onTooManyRedirects(WebView r3, Message r4, Message r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onTooManyRedirects(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView r3, KeyEvent r4) {
        Iterator<WebViewClient> r5 = this.f54924a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onUnhandledKeyEvent(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    public WebResourceResponse shouldInterceptRequest(WebView r4, String r5) {
        Iterator<WebViewClient> r3 = this.f54924a.iterator();
        WebResourceResponse r6 = null;
    L4:
        if (r3.hasNext() == false) goto L6;
        r6 = r3.next().shouldInterceptRequest(r4, r5);
        goto L4
    L6:
        return r6;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView r4, KeyEvent r5) {
        Iterator<WebViewClient> r3 = this.f54924a.iterator();
        boolean r6 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r6 = r3.next().shouldOverrideKeyEvent(r4, r5);
        goto L4
    L6:
        return r6;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r5, String r6) {
        Iterator<WebViewClient> r3 = this.f54924a.iterator();
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L8;
        boolean r7 = r3.next().shouldOverrideUrlLoading(r5, r6);
        if (r7 != true) goto L4;
        r4 = r7;
        goto L4
    L8:
        return r4;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        Iterator<WebViewClient> r6 = this.f54924a.iterator();     // Catch: Exception -> L7
    L4:
        if (r6.hasNext() == false) goto L9;
        r6.next().onReceivedError(r3, r4, r5);     // Catch: Exception -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r4, WebResourceRequest r5) {
        WebResourceResponse r3 = null;
        Iterator<WebViewClient> r6 = this.f54924a.iterator();     // Catch: Exception -> L8
    L5:
        if (r6.hasNext() == false) goto L10;
        r3 = r6.next().shouldInterceptRequest(r4, r5);     // Catch: Exception -> L8
        goto L5
    L10:
        return r3;
    L8:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r5, WebResourceRequest r6) {
        boolean r3 = false;
        Iterator<WebViewClient> r4 = this.f54924a.iterator();     // Catch: Exception -> L10
    L5:
        if (r4.hasNext() == false) goto L12;
        boolean r7 = r4.next().shouldOverrideUrlLoading(r5, r6);     // Catch: Exception -> L10
        if (r7 != true) goto L5;
        r3 = r7;
        goto L5
    L12:
        return r3;
    L10:
        e = move-exception;
        q0.b("CommonWebViewClient", e.getMessage());
        return r3;
    }
}

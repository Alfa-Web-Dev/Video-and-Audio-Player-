package com.iab.omid.library.vungle.webviewclient;

import ads_mobile_sdk.hj4;
import ads_mobile_sdk.ij4;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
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
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebViewClient f46180a;

    public b(@NonNull WebViewClient r3) {
        this.f46180a = r3;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView r3, String r4, boolean r5) {
        this.f46180a.doUpdateVisitedHistory(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView r3, Message r4, Message r5) {
        this.f46180a.onFormResubmission(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView r3, String r4) {
        this.f46180a.onLoadResource(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onPageCommitVisible(WebView r3, String r4) {
        this.f46180a.onPageCommitVisible(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        this.f46180a.onPageFinished(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        this.f46180a.onPageStarted(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public void onReceivedClientCertRequest(WebView r3, ClientCertRequest r4) {
        this.f46180a.onReceivedClientCertRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        this.f46180a.onReceivedError(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView r3, HttpAuthHandler r4, String r5, String r6) {
        this.f46180a.onReceivedHttpAuthRequest(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        this.f46180a.onReceivedHttpError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView r3, String r4, String r5, String r6) {
        this.f46180a.onReceivedLoginRequest(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        this.f46180a.onReceivedSslError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        return ij4.a(this.f46180a, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 27)
    public void onSafeBrowsingHit(WebView r3, WebResourceRequest r4, int r5, SafeBrowsingResponse r6) {
        hj4.a(this.f46180a, r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView r3, float r4, float r5) {
        this.f46180a.onScaleChanged(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView r3, KeyEvent r4) {
        this.f46180a.onUnhandledKeyEvent(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        return this.f46180a.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView r3, KeyEvent r4) {
        return this.f46180a.shouldOverrideKeyEvent(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 24)
    public boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        if (a.a(r4.getUrl().toString()) == false) goto L7;
        return true;
    L7:
        return this.f46180a.shouldOverrideUrlLoading(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        this.f46180a.onReceivedError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r3, String r4) {
        return this.f46180a.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        if (a.a(r4) == false) goto L7;
        return true;
    L7:
        return this.f46180a.shouldOverrideUrlLoading(r3, r4);
    }
}

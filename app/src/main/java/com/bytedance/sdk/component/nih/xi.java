package com.bytedance.sdk.component.nih;

import ads_mobile_sdk.ij4;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xi extends WebViewClient {
    private final List<String> lej;
    private final qam.InterfaceC0064qam nf;
    private final WebViewClient qam;

    public xi(qam.InterfaceC0064qam r3, WebViewClient r4, List<String> r5) {
        this.nf = r3;
        this.qam = r4;
        this.lej = r5;
    }

    private int qam(WebView r6) {
        WebBackForwardList r7 = r6.copyBackForwardList();     // Catch: Throwable -> L8
        if (r7 == null) goto L10;
        return r7.getCurrentIndex() + 1;
    L10:
        return -1;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "bOsvowq5fuSMQ9JTmCGyJ0P3", "XOs5thaue8KOXudcixSJJl/rNQ==", 107);
        return -1;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        this.qam.onPageFinished(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        qam.InterfaceC0064qam r6 = this.nf;
        if (r6 == null) goto L5;
        r6.qam(qam(r3));
    L5:
        this.qam.onPageStarted(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        this.qam.onReceivedError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        this.qam.onReceivedHttpError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        this.qam.onReceivedSslError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return ij4.a(this.qam, r3, r4);
    L7:
        return super.onRenderProcessGone(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r3, String r4) {
        return this.qam.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        qam.InterfaceC0064qam r5 = this.nf;
        if (r5 == null) goto L6;
        r5.qam();
    L6:
        return this.qam.shouldOverrideUrlLoading(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        this.qam.onReceivedError(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        String r5 = r4.getUrl().toString();
        if (nf.qam(this.lej, r5) == false) goto L8;
        qam.InterfaceC0064qam r6 = this.nf;
        if (r6 == null) goto L8;
        r6.qam();
    L8:
        return this.qam.shouldInterceptRequest(r3, r4);
    }
}

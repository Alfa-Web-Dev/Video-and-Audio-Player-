package ads_mobile_sdk;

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

/* JADX INFO: loaded from: classes.dex */
public final class l94 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebViewClient f9242a;

    public l94(WebViewClient r3) {
        this.f9242a = r3;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView r3, String r4, boolean r5) {
        this.f9242a.doUpdateVisitedHistory(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView r3, Message r4, Message r5) {
        this.f9242a.onFormResubmission(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView r3, String r4) {
        this.f9242a.onLoadResource(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView r3, String r4) {
        this.f9242a.onPageCommitVisible(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r3, String r4) {
        this.f9242a.onPageFinished(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r3, String r4, Bitmap r5) {
        this.f9242a.onPageStarted(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView r3, ClientCertRequest r4) {
        this.f9242a.onReceivedClientCertRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, int r4, String r5, String r6) {
        this.f9242a.onReceivedError(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView r3, HttpAuthHandler r4, String r5, String r6) {
        this.f9242a.onReceivedHttpAuthRequest(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        this.f9242a.onReceivedHttpError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView r3, String r4, String r5, String r6) {
        this.f9242a.onReceivedLoginRequest(r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        this.f9242a.onReceivedSslError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        return ij4.a(this.f9242a, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView r3, WebResourceRequest r4, int r5, SafeBrowsingResponse r6) {
        hj4.a(this.f9242a, r3, r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(WebView r3, float r4, float r5) {
        this.f9242a.onScaleChanged(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView r3, KeyEvent r4) {
        this.f9242a.onUnhandledKeyEvent(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        return this.f9242a.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView r3, KeyEvent r4) {
        return this.f9242a.shouldOverrideKeyEvent(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        if (k94.b(r4.getUrl().toString()) == false) goto L7;
        return true;
    L7:
        return this.f9242a.shouldOverrideUrlLoading(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        this.f9242a.onReceivedError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView r3, String r4) {
        return this.f9242a.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        if (k94.b(r4) == false) goto L7;
        return true;
    L7:
        return this.f9242a.shouldOverrideUrlLoading(r3, r4);
    }
}

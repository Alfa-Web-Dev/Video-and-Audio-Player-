package com.google.android.libraries.ads.mobile.sdk.h5;

import ads_mobile_sdk.hj4;
import ads_mobile_sdk.ij4;
import ads_mobile_sdk.j21;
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
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\rJ#\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\rJ%\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010!\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J-\u0010)\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0018\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J7\u00101\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b1\u00102J#\u00105\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J#\u00107\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b7\u00108J)\u0010<\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J7\u0010@\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u00100\u001a\u0004\u0018\u00010\t2\b\u0010>\u001a\u0004\u0018\u00010\t2\b\u0010?\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b@\u0010AJ#\u0010D\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010C\u001a\u0004\u0018\u00010BH\u0017¢\u0006\u0004\bD\u0010EJ5\u0010J\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010G\u001a\u00020F2\b\u0010I\u001a\u0004\u0018\u00010HH\u0017¢\u0006\u0004\bJ\u0010K¨\u0006L"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/h5/H5AdsWebViewClient;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "", "url", "", "onLoadResource", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "onPageCommitVisible", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "Landroid/webkit/WebResourceError;", "error", "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "errorResponse", "onReceivedHttpError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V", "Landroid/os/Message;", "dontResend", "resend", "onFormResubmission", "(Landroid/webkit/WebView;Landroid/os/Message;Landroid/os/Message;)V", "isReload", "doUpdateVisitedHistory", "(Landroid/webkit/WebView;Ljava/lang/String;Z)V", "Landroid/webkit/SslErrorHandler;", "handler", "Landroid/net/http/SslError;", "onReceivedSslError", "(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "Landroid/webkit/ClientCertRequest;", "onReceivedClientCertRequest", "(Landroid/webkit/WebView;Landroid/webkit/ClientCertRequest;)V", "Landroid/webkit/HttpAuthHandler;", "host", "realm", "onReceivedHttpAuthRequest", "(Landroid/webkit/WebView;Landroid/webkit/HttpAuthHandler;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "shouldOverrideKeyEvent", "(Landroid/webkit/WebView;Landroid/view/KeyEvent;)Z", "onUnhandledKeyEvent", "(Landroid/webkit/WebView;Landroid/view/KeyEvent;)V", "", "oldScale", "newScale", "onScaleChanged", "(Landroid/webkit/WebView;FF)V", "account", "args", "onReceivedLoginRequest", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/RenderProcessGoneDetail;", "detail", "onRenderProcessGone", "(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z", "", "threatType", "Landroid/webkit/SafeBrowsingResponse;", "callback", "onSafeBrowsingHit", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;ILandroid/webkit/SafeBrowsingResponse;)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class H5AdsWebViewClient extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebView f33800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H5AdsRequestHandler f33801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebViewClient f33802c;

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView r3, String r4, boolean r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L6;
        r6.doUpdateVisitedHistory(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView r3, Message r4, Message r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L6;
        r6.onFormResubmission(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView r3, String r4) {
        Intrinsics.h(r3, "view");
        Unit r5 = null;
        if (Intrinsics.c(this.f33800a, r3) == false) goto L14;
        if (r4 != null) goto L6;
    L8:
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L11;
        r6.onLoadResource(r3, r4);
        r5 = Unit.f86163a;
    L11:
        if (r5 != null) goto L16;
        super.onLoadResource(r3, r4);
        return;
    L16:
        return;
    L6:
        if (this.f33801b.a(r4) == false) goto L8;
        return;
    L14:
        j21.a("H5AdsWebViewClient must be attached to the same WebVew which was passed in the constructor.", null);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView r3, String r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 == null) goto L6;
        r5.onPageCommitVisible(r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 == null) goto L6;
        r5.onPageFinished(r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L6;
        r6.onPageStarted(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView r3, ClientCertRequest r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 == null) goto L6;
        r5.onReceivedClientCertRequest(r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 != null) goto L5;
        return;
    L5:
        r6.onReceivedError(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView r3, HttpAuthHandler r4, String r5, String r6) {
        WebViewClient r7 = this.f33802c;
        if (r7 == null) goto L6;
        r7.onReceivedHttpAuthRequest(r3, r4, r5, r6);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L6;
        r6.onReceivedHttpError(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView r3, String r4, String r5, String r6) {
        WebViewClient r7 = this.f33802c;
        if (r7 == null) goto L6;
        r7.onReceivedLoginRequest(r3, r4, r5, r6);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L6;
        r6.onReceivedSslError(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 != null) goto L5;
        return false;
    L5:
        return ij4.a(r5, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView r3, WebResourceRequest r4, int r5, SafeBrowsingResponse r6) {
        WebViewClient r7 = this.f33802c;
        if (r7 == null) goto L6;
        hj4.a(r7, r3, r4, r5, r6);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView r3, float r4, float r5) {
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L6;
        r6.onScaleChanged(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView r3, KeyEvent r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 == null) goto L6;
        r5.onUnhandledKeyEvent(r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 != null) goto L5;
        return null;
    L5:
        return r5.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView r3, KeyEvent r4) {
        WebViewClient r5 = this.f33802c;
        if (r5 != null) goto L5;
        return false;
    L5:
        return r5.shouldOverrideKeyEvent(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        Intrinsics.h(r4, "request");
        if (r3 != null) goto L5;
    L9:
        String r5 = r4.getUrl().toString();
        Intrinsics.g(r5, "toString(...)");
        if (this.f33801b.a(r5) == false) goto L13;
        return true;
    L13:
        WebViewClient r6 = this.f33802c;
        if (r6 == null) goto L18;
        return r6.shouldOverrideUrlLoading(r3, r4);
    L18:
        return super.shouldOverrideUrlLoading(r3, r4);
    L5:
        if (Intrinsics.c(this.f33800a, r3) == true) goto L9;
        j21.a("H5AdsWebViewClient must be attached to the same WebVew which was passed in the constructor.", null);
        return false;
    }
}

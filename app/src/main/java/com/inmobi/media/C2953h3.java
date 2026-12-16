package com.inmobi.media;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.inmobi.media.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2953h3 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f48382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f48383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2978i3 f48384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S2 f48385d;

    public C2953h3(AtomicBoolean r3, Ref.ObjectRef r4, C2978i3 r5, S2 r6) {
        this.f48382a = r3;
        this.f48383b = r4;
        this.f48384c = r5;
        this.f48385d = r6;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r4, String r5) {
        C2978i3.a(this.f48382a, this.f48383b, this.f48384c, this.f48385d, true);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, int r4, String r5, String r6) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r5, "description");
        Intrinsics.h(r6, "failingUrl");
        C2978i3.a(this.f48382a, this.f48383b, this.f48384c, this.f48385d, false);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "request");
        Intrinsics.h(r5, "errorResponse");
        C2978i3.a(this.f48382a, this.f48383b, this.f48384c, this.f48385d, false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r6, RenderProcessGoneDetail r7) {
        Intrinsics.h(r6, "view");
        Intrinsics.h(r7, "detail");
        C2978i3.a(this.f48382a, this.f48383b, this.f48384c, this.f48385d, false);
        return oo.a(r6, r7, "click_mgr");
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "request");
        if (this.f48385d.f47390d == false) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r4.getUrl().toString(), this.f48385d.f47388b) == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "request");
        Intrinsics.h(r5, "error");
        C2978i3.a(this.f48382a, this.f48383b, this.f48384c, this.f48385d, false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "url");
        S2 r5 = this.f48385d;
        if (r5.f47390d == false) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r4, r5.f47388b) == true) goto L10;
        return true;
    L10:
        return false;
    }
}

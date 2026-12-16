package com.vungle.ads.internal.ui;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f81353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewRenderProcess f81354b;

    public n(WebView r3, WebViewRenderProcess r4) {
        this.f81353a = r3;
        this.f81354b = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("onRenderProcessUnresponsive(Title = ");
        r3.append(this.f81353a.getTitle());
        r3.append(", URL = ");
        r3.append(this.f81353a.getOriginalUrl());
        r3.append(", (webViewRenderProcess != null) = ");
        if (this.f81354b == null) goto L5;
        boolean r4 = true;
    L6:
        r3.append(r4);
        return r3.toString();
    L5:
        r4 = false;
        goto L6
    }
}

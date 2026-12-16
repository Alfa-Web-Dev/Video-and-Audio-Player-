package com.vungle.ads.internal.ui;

import android.webkit.WebView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f81360a;

    public t(WebView r3) {
        this.f81360a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("onRenderProcessGone url: ");
        WebView r4 = this.f81360a;
        if (r4 == null) goto L5;
        String r5 = r4.getUrl();
    L6:
        r3.append(r5);
        return r3.toString();
    L5:
        r5 = null;
        goto L6
    }
}

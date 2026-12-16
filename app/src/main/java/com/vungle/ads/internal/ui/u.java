package com.vungle.ads.internal.ui;

import ads_mobile_sdk.pl4;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f81361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RenderProcessGoneDetail f81362b;

    public u(WebView r3, RenderProcessGoneDetail r4) {
        this.f81361a = r3;
        this.f81362b = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("onRenderProcessGone url: ");
        WebView r4 = this.f81361a;
        Boolean r5 = null;
        if (r4 == null) goto L5;
        String r6 = r4.getUrl();
    L6:
        r3.append(r6);
        r3.append(", did crash: ");
        RenderProcessGoneDetail r7 = this.f81362b;
        if (r7 == null) goto L9;
        r5 = Boolean.valueOf(pl4.a(r7));
    L9:
        r3.append(r5);
        return r3.toString();
    L5:
        r6 = null;
        goto L6
    }
}

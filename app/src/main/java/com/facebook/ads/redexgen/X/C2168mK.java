package com.facebook.ads.redexgen.X;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2168mK extends WebViewClient {
    public final /* synthetic */ CallableC2169mL A00;

    public C2168mK(CallableC2169mL r3) {
        this.A00 = r3;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        AbstractC2609tX.A0D(AbstractC2128lf.A2j);
        return true;
    }
}

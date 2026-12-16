package com.facebook.ads.redexgen.X;

import android.webkit.WebView;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC2169mL implements Callable<String> {
    public final /* synthetic */ C2097lA A00;

    public CallableC2169mL(C2097lA r3) {
        this.A00 = r3;
    }

    private final String A00() {
        String browserUserAgent = AbstractC2170mM.A03.get();
        if (browserUserAgent == null) goto L5;
        return browserUserAgent;
    L5:
        WebView r3 = new WebView(this.A00.getApplicationContext());
        r3.setWebViewClient(new C2168mK(this));
        String r4 = r3.getSettings().getUserAgentString();
        r3.destroy();
        if (r4 == null) goto L8;
        AbstractC2170mM.A03.set(r4);
    L8:
        return r4;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ String call() throws Exception {
        return A00();
    }
}

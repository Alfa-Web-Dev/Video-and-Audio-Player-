package com.iab.omid.library.bytedance2.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public a(String r3, WebView r4) {
        super(r3);
        if (r4 != null) goto L5;
    L7:
        a(r4);
        return;
    L5:
        if (r4.getSettings().getJavaScriptEnabled() == true) goto L7;
        r4.getSettings().setJavaScriptEnabled(true);
        goto L7
    }
}

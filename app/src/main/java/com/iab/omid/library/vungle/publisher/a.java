package com.iab.omid.library.vungle.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public a(String r3, WebView r4) {
        super(r3);
        if (r4 == null) goto L5;
        com.iab.omid.library.vungle.webviewclient.a.a(r4);
    L5:
        if (r4 != null) goto L7;
    L9:
        a(r4);
        return;
    L7:
        if (r4.getSettings().getJavaScriptEnabled() == true) goto L9;
        r4.getSettings().setJavaScriptEnabled(true);
        goto L9
    }
}

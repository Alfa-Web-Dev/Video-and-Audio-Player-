package com.mbridge.msdk.config.dynamic.baseview.webview.client;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public class a extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.webview.listener.a f52719b;

    public a() {
        this.f52718a = "MBWebChromeClient";
    }

    public void a(com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r3) {
        this.f52719b = r3;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView r3, int r4) {
        super.onProgressChanged(r3, r4);
        com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r5 = this.f52719b;
        if (r5 == null) goto L6;
        r5.onProgressChanged(r3, r4);
        return;
    }
}

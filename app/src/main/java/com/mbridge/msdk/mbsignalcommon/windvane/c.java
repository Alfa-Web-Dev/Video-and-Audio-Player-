package com.mbridge.msdk.mbsignalcommon.windvane;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public interface c {
    void a(WebView r3, int r4);

    void b(WebView r3, int r4);

    void onPageFinished(WebView r3, String r4);

    void onPageStarted(WebView r3, String r4, Bitmap r5);

    void onProgressChanged(WebView r3, int r4);

    void onReceivedError(WebView r3, int r4, String r5, String r6);

    void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5);

    void onRenderProcessGone(WebView r3);

    boolean shouldOverrideUrlLoading(WebView r3, String r4);
}

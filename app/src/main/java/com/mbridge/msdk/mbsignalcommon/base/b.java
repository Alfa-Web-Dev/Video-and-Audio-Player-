package com.mbridge.msdk.mbsignalcommon.base;

import android.net.http.SslError;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f54863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.windvane.c f54864b;

    public b() {
    }

    protected boolean a(String r3, String r4) {
        File r5 = new File(r3).getCanonicalFile();     // Catch: Exception -> L4
        File r6 = new File(r4).getCanonicalFile();     // Catch: Exception -> L4
        return r5.getPath().startsWith(r6.getPath());
    L4:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        super.onPageFinished(r3, r4);
        com.mbridge.msdk.mbsignalcommon.windvane.c r5 = this.f54864b;
        if (r5 == null) goto L6;
        r5.onPageFinished(r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        super.onReceivedError(r3, r4, r5, r6);
        com.mbridge.msdk.mbsignalcommon.windvane.c r7 = this.f54864b;
        if (r7 == null) goto L6;
        r7.onReceivedError(r3, r4, r5, r6);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        super.onReceivedSslError(r3, r4, r5);
        com.mbridge.msdk.mbsignalcommon.windvane.c r6 = this.f54864b;
        if (r6 == null) goto L6;
        r6.onReceivedSslError(r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        q0.b("BaseWebViewClient", "WebView called onRenderProcessGone");
        if (r3 != null) goto L19;
    L13:
        com.mbridge.msdk.mbsignalcommon.windvane.c r5 = this.f54864b;     // Catch: Throwable -> L7
        if (r5 == null) goto L16;
        r5.onRenderProcessGone(r3);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        q0.b("BaseWebViewClient", th.getMessage());
        return true;
    L16:
        return true;
    L19:
        ViewGroup r6 = (ViewGroup) r3.getParent();     // Catch: Throwable -> L7
        if (r6 == null) goto L10;
        r6.removeView(r3);     // Catch: Throwable -> L7
    L10:
        if ((r3 instanceof WindVaneWebView) == false) goto L12;
        ((WindVaneWebView) r3).release();     // Catch: Throwable -> L7
        goto L13
    L12:
        r3.destroy();     // Catch: Throwable -> L7
        goto L13
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        a r5 = this.f54863a;
        if (r5 != null) goto L5;
    L8:
        com.mbridge.msdk.mbsignalcommon.windvane.c r6 = this.f54864b;
        if (r6 == null) goto L12;
        r6.shouldOverrideUrlLoading(r3, r4);
    L12:
        return super.shouldOverrideUrlLoading(r3, r4);
    L5:
        if (r5.a(r4) == false) goto L8;
        return true;
    }

    public void a(a r3) {
        this.f54863a = r3;
    }

    public a a() {
        return this.f54863a;
    }

    public void a(com.mbridge.msdk.mbsignalcommon.windvane.c r3) {
        this.f54864b = r3;
    }
}

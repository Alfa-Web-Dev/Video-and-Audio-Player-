package androidx.webkit;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WebViewRenderProcessClient {
    public WebViewRenderProcessClient() {
    }

    public abstract void onRenderProcessResponsive(WebView r3, WebViewRenderProcess r4);

    public abstract void onRenderProcessUnresponsive(WebView r3, WebViewRenderProcess r4);
}

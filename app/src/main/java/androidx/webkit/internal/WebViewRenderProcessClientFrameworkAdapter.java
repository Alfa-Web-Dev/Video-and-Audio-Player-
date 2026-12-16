package androidx.webkit.internal;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(29)
public class WebViewRenderProcessClientFrameworkAdapter extends WebViewRenderProcessClient {
    private final androidx.webkit.WebViewRenderProcessClient mWebViewRenderProcessClient;

    public WebViewRenderProcessClientFrameworkAdapter(androidx.webkit.WebViewRenderProcessClient r3) {
        this.mWebViewRenderProcessClient = r3;
    }

    public androidx.webkit.WebViewRenderProcessClient getFrameworkRenderProcessClient() {
        return this.mWebViewRenderProcessClient;
    }

    public void onRenderProcessResponsive(WebView r3, WebViewRenderProcess r4) {
        this.mWebViewRenderProcessClient.onRenderProcessResponsive(r3, WebViewRenderProcessImpl.forFrameworkObject(r4));
    }

    public void onRenderProcessUnresponsive(WebView r3, WebViewRenderProcess r4) {
        this.mWebViewRenderProcessClient.onRenderProcessUnresponsive(r3, WebViewRenderProcessImpl.forFrameworkObject(r4));
    }
}

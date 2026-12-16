package ads_mobile_sdk;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hj4 {
    public static /* bridge */ /* synthetic */ void a(WebViewClient r3, WebView r4, WebResourceRequest r5, int r6, SafeBrowsingResponse r7) {
        r3.onSafeBrowsingHit(r4, r5, r6, r7);
    }
}

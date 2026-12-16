package ads_mobile_sdk;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ij4 {
    public static /* bridge */ /* synthetic */ boolean a(WebViewClient r3, WebView r4, RenderProcessGoneDetail r5) {
        return r3.onRenderProcessGone(r4, r5);
    }
}

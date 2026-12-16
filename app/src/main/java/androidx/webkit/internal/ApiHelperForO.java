package androidx.webkit.internal;

import ads_mobile_sdk.aj4;
import android.content.pm.PackageInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(26)
public class ApiHelperForO {
    private ApiHelperForO() {
    }

    public static PackageInfo getCurrentWebViewPackage() {
        return androidx.javascriptengine.n.a();
    }

    public static boolean getSafeBrowsingEnabled(WebSettings r3) {
        return c.a(r3);
    }

    public static WebChromeClient getWebChromeClient(WebView r3) {
        return a.a(r3);
    }

    public static WebViewClient getWebViewClient(WebView r3) {
        return aj4.a(r3);
    }

    public static void setSafeBrowsingEnabled(WebSettings r3, boolean r4) {
        b.a(r3, r4);
    }
}

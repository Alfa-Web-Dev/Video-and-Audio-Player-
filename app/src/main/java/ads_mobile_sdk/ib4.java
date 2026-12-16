package ads_mobile_sdk;

import android.util.Log;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ib4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f6928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jb4 f6929b;

    public ib4(WebView r3, jb4 r4) {
        rj2.b(r3, "WebView is null");
        this.f6928a = r3;
        this.f6929b = r4;
    }

    public final void a() {
    L11:
        this.f6929b.b();
        return;
    L3:
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER) == true) goto L13;
        this.f6929b.b();     // Catch: NoClassDefFoundError -> L11
        return;
    L13:
        WebViewCompat.removeWebMessageListener(this.f6928a, this.f6929b.a());     // Catch: Exception -> L8
        hb4 r3 = new hb4(this);     // Catch: Exception -> L8
        WebViewCompat.addWebMessageListener(this.f6928a, this.f6929b.a(), new HashSet(Arrays.asList(new String[]{ProxyConfig.MATCH_ALL_SCHEMES})), r3);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Log.e("OMIDLIB", "Error adding WebView listener", e);
        this.f6929b.b();
    }
}

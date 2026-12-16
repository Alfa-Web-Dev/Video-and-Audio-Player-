package com.iab.omid.library.vungle.messagelistener;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.iab.omid.library.vungle.utils.d;
import com.iab.omid.library.vungle.utils.g;
import com.iab.omid.library.vungle.utils.i;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i f46101c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebView f46102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f46103b;

    /* JADX INFO: renamed from: com.iab.omid.library.vungle.messagelistener.a$a, reason: collision with other inner class name */
    public class C0213a implements WebViewCompat.WebMessageListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f46104a;

        public C0213a(a r3) {
            this.f46104a = r3;
        }

        @Override // androidx.webkit.WebViewCompat.WebMessageListener
        public void onPostMessage(WebView r3, WebMessageCompat r4, Uri r5, boolean r6, JavaScriptReplyProxy r7) {
            a.a(this.f46104a, r4.getData());
        }
    }

    static {
        f46101c = new i();
    }

    public a(WebView r3, b r4) {
        g.a(r3, "WebView is null");
        this.f46102a = r3;
        this.f46103b = r4;
    }

    public void a() {
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER) == true) goto L15;
        this.f46103b.onWebMessageListenerUnsupported();     // Catch: NoClassDefFoundError -> L12
        return;
    L15:
        b();     // Catch: Exception -> L8
        C0213a r3 = new C0213a(this);     // Catch: Exception -> L8
        f46101c.a(this.f46102a, this.f46103b.getListenerName(), new HashSet(Arrays.asList(new String[]{ProxyConfig.MATCH_ALL_SCHEMES})), r3);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        d.a("Error adding WebView listener", e);
    L10:
        this.f46103b.onWebMessageListenerUnsupported();
    }

    public void b() {
        f46101c.a(this.f46102a, this.f46103b.getListenerName());
    }

    public static /* synthetic */ void a(a r3, String r4) {
        r3.a(r4);
    }

    private void a(String r3) {
        JSONObject r4 = new JSONObject(r3);     // Catch: JSONException -> L4
        String r5 = r4.getString("method");     // Catch: JSONException -> L4
        JSONObject r6 = r4.getJSONObject("data");     // Catch: JSONException -> L4
        this.f46103b.onMessageReceived(r5, r6);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error parsing JS message", e);
    }
}

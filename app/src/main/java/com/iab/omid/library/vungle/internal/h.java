package com.iab.omid.library.vungle.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.vungle.adsession.ErrorType;
import cz.msebera.android.httpclient.message.TokenParser;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f46086a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebView f46087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f46088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h f46089c;

        public a(h r3, WebView r4, String r5) {
            this.f46089c = r3;
            this.f46087a = r4;
            this.f46088b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f46089c.c(this.f46087a, this.f46088b);
        }
    }

    static {
        f46086a = new h();
    }

    private h() {
    }

    public static final h a() {
        return f46086a;
    }

    public void b(WebView r3, String r4) {
        a(r3, "publishImpressionEvent", new Object[]{r4});
    }

    public void c(WebView r3, String r4, String r5) {
        a(r3, "setState", new Object[]{r5, r4});
    }

    public void d(WebView r3, String r4, String r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L8;
        c(r3, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", r4).replace("%INJECTION_ID%", r5));
        return;
    }

    public void a(WebView r3, String r4) {
        a(r3, "finishSession", new Object[]{r4});
    }

    public void b(WebView r3, String r4, String r5) {
        a(r3, "setNativeViewHierarchy", new Object[]{r5, r4});
    }

    public boolean c(WebView r4, String r5) {
        if (r4 != null) goto L5;
    L15:
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        r4.evaluateJavascript(r5, null);     // Catch: Exception -> L9 IllegalStateException -> L11
    L19:
        return true;
    L11:
        r4.loadUrl("javascript: " + r5);     // Catch: Exception -> L9
        return true;
    L9:
        e = move-exception;
        StringBuilder r6 = l.a("Unable to inject javascript: ");
        r6.append(e.getMessage());
        com.iab.omid.library.vungle.utils.d.d(r6.toString());
        goto L15
    }

    public void a(WebView r3, String r4, float r5) {
        a(r3, "setDeviceVolume", new Object[]{Float.valueOf(r5), r4});
    }

    public void b(WebView r3, String r4, @Nullable JSONObject r5) {
        a(r3, "publishLoadedEvent", new Object[]{r5, r4});
    }

    public void a(WebView r3, String r4, ErrorType r5, String r6) {
        a(r3, "error", new Object[]{r5.toString(), r6, r4});
    }

    public void b(WebView r3, @NonNull JSONObject r4) {
        a(r3, "setSupportedAttestations", new Object[]{r4});
    }

    public void a(WebView r3, String r4, String r5) {
        a(r3, "setDeviceLockState", new Object[]{r5});
    }

    public void a(WebView r3, String r4, String r5, @Nullable JSONObject r6) {
        a(r3, "publishMediaEvent", new Object[]{r5, r6, r4});
    }

    public void a(WebView r3, String r4, JSONObject r5) {
        a(r3, "init", new Object[]{r5, r4});
    }

    public void a(WebView r3, String r4, JSONObject r5, JSONObject r6, JSONObject r7) {
        a(r3, "startSession", new Object[]{r4, r5, r6, r7});
    }

    @VisibleForTesting
    public void a(WebView r3, String r4, Object... r5) {
        if (r3 == null) goto L5;
        StringBuilder r6 = new StringBuilder(128);
        r6.append("if(window.omidBridge!==undefined){omidBridge.");
        r6.append(r4);
        r6.append("(");
        a(r6, r5);
        r6.append(")}");
        a(r3, r6);
        return;
    L5:
        com.iab.omid.library.vungle.utils.d.c("The WebView is null for " + r4);
    }

    @VisibleForTesting
    public void a(WebView r4, StringBuilder r5) {
        String r6 = r5.toString();
        Handler r3 = r4.getHandler();
        if (r3 != null) goto L6;
        r3 = new Handler(Looper.getMainLooper());
    L6:
        if (Looper.myLooper() != r3.getLooper()) goto L9;
        c(r4, r6);
        return;
    L9:
        r3.post(new a(this, r4, r6));
    }

    public void a(WebView r3, @NonNull JSONObject r4) {
        a(r3, "setLastActivity", new Object[]{r4});
    }

    @VisibleForTesting
    public void a(StringBuilder r5, Object[] r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.length <= 0) goto L26;
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L19;
        Object r7 = r6[r4];
        if (r7 != null) goto L12;
        String r8 = "null";
    L10:
        r5.append(r8);
    L18:
        r5.append(",");
        r4 = r4 + 1;
        goto L6
    L12:
        if ((r7 instanceof String) == false) goto L17;
        r8 = r7.toString();
        if (r8.startsWith("{") == true) goto L10;
        r5.append(TokenParser.DQUOTE);
        r5.append(r8);
        r5.append(TokenParser.DQUOTE);
        goto L18
    L17:
        r5.append(r7);
        goto L18
    L19:
        r5.setLength(r5.length() - 1);
        return;
    }
}

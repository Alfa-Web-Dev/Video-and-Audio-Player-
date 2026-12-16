package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public final class zg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zg2 f19897a = null;

    static {
        f19897a = new zg2();
    }

    public zg2() {
    }

    public final void a(WebView r5, String r6, Object... r7) {
        if (r5 == null) goto L33;
        StringBuilder r3 = new StringBuilder(128);
        r3.append("if(window.omidBridge!==undefined){omidBridge.");
        r3.append(r6);
        r3.append("(");
        if (r7.length <= 0) goto L19;
        int r8 = r7.length;
        int r4 = 0;
    L6:
        if (r4 >= r8) goto L18;
        Object r9 = r7[r4];
        if (r9 != null) goto L11;
        r3.append("null");
    L17:
        r3.append(",");
        r4 = r4 + 1;
        goto L6
    L11:
        if ((r9 instanceof String) == false) goto L16;
        String r10 = r9.toString();
        if (r10.startsWith("{") == false) goto L15;
        r3.append(r10);
        goto L17
    L15:
        r3.append(TokenParser.DQUOTE);
        r3.append(r10);
        r3.append(TokenParser.DQUOTE);
        goto L17
    L16:
        r3.append(r9);
        goto L17
    L18:
        r3.setLength(r3.length() - 1);
    L19:
        r3.append(")}");
        String r11 = r3.toString();
        Handler r12 = r5.getHandler();
        if (r12 != null) goto L23;
        r12 = new Handler(Looper.getMainLooper());
    L23:
        if (Looper.myLooper() != r12.getLooper()) goto L26;
        a(r5, r11);
        return;
    L26:
        r12.post(new yg2(this, r5, r11));
        return;
    }

    public static void a(WebView r3, String r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L14;
        return;
    L14:
        r3.evaluateJavascript(r4, null);     // Catch: IllegalStateException -> L9 Exception -> L11
        return;
    L11:
        e = move-exception;
        e.getMessage();
        return;
    L9:
        r3.loadUrl("javascript: " + r4);     // Catch: Exception -> L11
    }
}

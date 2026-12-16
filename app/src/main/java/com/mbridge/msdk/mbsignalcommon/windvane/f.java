package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f54997a;

    static {
        f54997a = new f();
    }

    private f() {
    }

    public static f a() {
        return f54997a;
    }

    public void b(Object r3, String r4) {
        if ((r3 instanceof a) == false) goto L23;
        a r5 = (a) r3;
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r6 = String.format("javascript:window.WindVane.onSuccess(%s,'');", new Object[]{r5.f54980g});
    L8:
        WindVaneWebView r7 = r5.f54975b;
        if (r7 != null) goto L11;
        return;
    L11:
        if (r7.isDestoryed() == true) goto L25;
        r5.f54975b.loadUrl(r6);     // Catch: Throwable -> L14 Exception -> L16
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        th = move-exception;
        th.printStackTrace();
        return;
    L25:
        return;
    L7:
        String r8 = i.a(r4);
        r6 = String.format("javascript:window.WindVane.onSuccess(%s,'%s');", new Object[]{r5.f54980g, r8});
        goto L8
    }

    public void a(Object r3, String r4, String r5) {
        if ((r3 instanceof a) == false) goto L23;
        a r6 = (a) r3;
        if (TextUtils.isEmpty(r5) == false) goto L7;
        String r7 = String.format("javascript:window.WindVane.fireEvent('%s', '');", new Object[]{r4});
    L8:
        WindVaneWebView r8 = r6.f54975b;
        if (r8 != null) goto L11;
        return;
    L11:
        if (r8.isDestoryed() == true) goto L25;
        r6.f54975b.loadUrl(r7);     // Catch: Throwable -> L14 Exception -> L16
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        th = move-exception;
        th.printStackTrace();
        return;
    L25:
        return;
    L7:
        r7 = String.format("javascript:window.WindVane.fireEvent('%s','%s');", new Object[]{r4, i.a(r5)});
        goto L8
    }

    public void a(WebView r3, String r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        String r6 = String.format("javascript:window.WindVane.fireEvent('%s', '');", new Object[]{r4});
    L6:
        if (r3 != null) goto L8;
        return;
    L8:
        if ((r3 instanceof WindVaneWebView) == true) goto L10;
    L19:
        r3.loadUrl(r6);     // Catch: Throwable -> L14 Exception -> L16
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        th = move-exception;
        th.printStackTrace();
        return;
    L10:
        if (((WindVaneWebView) r3).isDestoryed() == false) goto L19;
        return;
    L5:
        r6 = String.format("javascript:window.WindVane.fireEvent('%s','%s');", new Object[]{r4, i.a(r5)});
        goto L6
    }

    public void a(Object r3, String r4) {
        if ((r3 instanceof a) == false) goto L23;
        a r5 = (a) r3;
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String.format("javascript:window.WindVane.onFailure(%s,'');", new Object[]{r5.f54980g});
    L8:
        String r6 = String.format("javascript:window.WindVane.onFailure(%s,'%s');", new Object[]{r5.f54980g, r4});
        WindVaneWebView r7 = r5.f54975b;
        if (r7 != null) goto L11;
        return;
    L11:
        if (r7.isDestoryed() == true) goto L25;
        r5.f54975b.loadUrl(r6);     // Catch: Throwable -> L14 Exception -> L16
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        th = move-exception;
        th.printStackTrace();
        return;
    L25:
        return;
    L7:
        r4 = i.a(r4);
        goto L8
    }

    public void a(WebView r5) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L5 Exception -> L6
        r3.put("api_version", "1.0.0");     // Catch: Throwable -> L5 Exception -> L6
        String r4 = Base64.encodeToString(r3.toString().getBytes(), 2);     // Catch: Throwable -> L5 Exception -> L6
        a().a(r5, com.mbridge.msdk.mbsignalcommon.base.e.f54875j, r4);     // Catch: Throwable -> L5 Exception -> L6
        return;
    L6:
        a().a(r5, com.mbridge.msdk.mbsignalcommon.base.e.f54875j, "");
        return;
    L5:
        a().a(r5, com.mbridge.msdk.mbsignalcommon.base.e.f54875j, "");
    }
}

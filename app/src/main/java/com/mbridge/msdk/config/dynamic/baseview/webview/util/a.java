package com.mbridge.msdk.config.dynamic.baseview.webview.util;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return null;
    L6:
        Uri r3 = Uri.parse(r5);
        String r4 = r3.getScheme();
        Object[] r6 = r3.getQueryParameterNames().toArray();
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if (r4.equals("js") == false) goto L13;
        return "javascript:" + r3.getQueryParameter(String.valueOf(r6[0]));
    L13:
        if (TextUtils.isEmpty(r4) == false) goto L15;
        return r5;
    L15:
        if (r4.equals("mv") == false) goto L23;
        String r7 = r3.getQueryParameter(String.valueOf(r6[0]));
        if (r6.length <= 1) goto L19;
        String r8 = r3.getQueryParameter(String.valueOf(r6[1]));
    L21:
        return "javascript:window.WindVane." + r3.getHost() + "(" + r7 + "," + r8 + ");";
    L19:
        r8 = "";
        goto L21
    L23:
        return r5;
    }
}

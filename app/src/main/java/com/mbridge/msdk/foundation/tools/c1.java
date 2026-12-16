package com.mbridge.msdk.foundation.tools;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public class c1 {
    public static String a(String r3) {
    L9:
        e = move-exception;
        q0.b("UriUtil", e.getMessage());
        return "";
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
    L11:
        return "";
    L6:
        if (URLUtil.isValidUrl(r3) == false) goto L11;
        return new URL(r3).getHost();
    }

    public static String b(String r3) {
    L8:
        e = move-exception;
        q0.b("UriUtil", e.getMessage());
        return "";
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r3;
    L5:
        if (URLUtil.isValidUrl(r3) == false) goto L14;
        return new URL(r3).getPath();
    L14:
        return r3;
    }

    public static int c(String r3) {
    L10:
        e = move-exception;
        q0.b("UriUtil", e.getMessage());
        return 0;
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return 0;
    L5:
        if (URLUtil.isValidUrl(r3) == false) goto L7;
    L8:
        return Uri.parse(r3).getQueryParameterNames().size();
    L7:
        if (e(r3) == true) goto L8;
        return 0;
    }

    public static String d(String r3) {
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L4
        return r4.getScheme() + "://" + r4.getHost() + r4.getPath();
    L4:
        e = move-exception;
        q0.b("UriUtil", e.getMessage());
        return "";
    }

    public static boolean e(String r3) {
        if (r3 != null) goto L5;
    L10:
        return false;
    L5:
        if (r3.length() <= 5) goto L10;
        if (r3.substring(0, 6).equalsIgnoreCase("tcp://") == false) goto L10;
        return true;
    }

    public static String a(String r3, String r4) {
    L8:
        e = move-exception;
        q0.b("UriUtil", e.getMessage());
        return "";
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r3;
    L5:
        if (URLUtil.isValidUrl(r3) == false) goto L14;
        return Uri.parse(r3).getQueryParameter(r4);
    L14:
        return r3;
    }
}

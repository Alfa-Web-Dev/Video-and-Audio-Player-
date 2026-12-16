package com.mbridge.msdk.thrid.okhttp.internal.http;

import cz.msebera.android.httpclient.client.methods.HttpPatch;

/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static boolean a(String r3) {
        if (r3.equals("GET") == false) goto L5;
        return false;
    L5:
        if (r3.equals("HEAD") == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean b(String r3) {
        return !r3.equals("PROPFIND");
    }

    public static boolean c(String r3) {
        return r3.equals("PROPFIND");
    }

    public static boolean d(String r3) {
        if (r3.equals("POST") == false) goto L5;
        return true;
    L5:
        if (r3.equals("PUT") == false) goto L7;
        return true;
    L7:
        if (r3.equals(HttpPatch.METHOD_NAME) == false) goto L9;
        return true;
    L9:
        if (r3.equals("PROPPATCH") == false) goto L11;
        return true;
    L11:
        if (r3.equals("REPORT") == true) goto L20;
        return false;
    L20:
        return true;
    }
}
